package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {

            // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);


            // TODO: Test GetProduct and GetAvailableProducts.
            System.out.println("=== GetProduct ===");

            int[] productIds = {101, 102, 103};

            for (int id : productIds) {

                ProductRequest request = ProductRequest.newBuilder()
                        .setProductId(id)
                        .build();

                Product product = stub.getProduct(request);

                System.out.println(product);
            }

            System.out.println("=== GetAvailableProducts ===");

            ProductListRequest listRequest =
                    ProductListRequest.newBuilder().build();

            ProductListResponse response =
                    stub.getAvailableProducts(listRequest);

            for (Product product : response.getProductsList()) {
                System.out.println(product);
            }


            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            System.out.println("=== NOT_FOUND Test ===");

            try {
                ProductRequest unknownRequest = ProductRequest.newBuilder()
                        .setProductId(999)
                        .build();

                stub.getProduct(unknownRequest);

            } catch (StatusRuntimeException e) {
                System.out.println("Status: " + e.getStatus().getCode());
            }

            System.out.println("=== Deadline Test ===");

            try {
                ProductRequest deadlineRequest = ProductRequest.newBuilder()
                        .setProductId(101)
                        .build();

                Product product = stub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(deadlineRequest);

                System.out.println(product);

            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Deadline exceeded!");
                } else {
                    System.out.println(e.getStatus());
                }
            }


            // TODO: Consume StreamProducts and display products as they arrive.
            System.out.println("=== StreamProducts ===");

            Iterator<Product> products = stub.streamProducts(listRequest);

            while (products.hasNext()) {
                Product product = products.next();
                System.out.println(product);
            }
            // Task 5.1: Serialization and Deserialization

            System.out.println("=== Serialization Test ===");

            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] data = request.toByteArray();

            System.out.print("Hexadecimal: ");

            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }

            System.out.println();

            ProductRequest decodedRequest = ProductRequest.parseFrom(data);

            System.out.println("Decoded ID: " + decodedRequest.getProductId());


        } finally {

            // TODO: Shut down the channel in a finally block.
            channel.shutdown();

            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                channel.shutdownNow();
            }
        }
    }
}