package com.zls;

import redis.clients.jedis.Jedis;
import com.google.gson.Gson;

public class RedisPersonTest {

    public static void main(String[] args) {
        Gson gson = new Gson();

        try (Jedis jedis = new Jedis("localhost", 6379)) {

            // Bağlantı testi
            System.out.println("Redis bağlantısı: " + jedis.ping());

            // 1. 10.000 Person ekle
            long insertStart = System.currentTimeMillis();
            for (int i = 1; i <= 10000; i++) {
                Person p = new Person(i, "Person_" + i, 20 + (i % 50));
                String json = gson.toJson(p);
                jedis.set("person:" + i, json);
            }
            long insertEnd = System.currentTimeMillis();
            System.out.println("10.000 kayıt eklendi. Süre: " + (insertEnd - insertStart) + " ms");

            // 2. 10.000 Person'ın TAMAMINI geri çek
            long retrieveStart = System.currentTimeMillis();
            Person[] retrievedPeople = new Person[10000];
            for (int i = 1; i <= 10000; i++) {
                String json = jedis.get("person:" + i);
                retrievedPeople[i - 1] = gson.fromJson(json, Person.class);
            }
            long retrieveEnd = System.currentTimeMillis();
            System.out.println("10.000 kayıt geri çekildi. Süre: " + (retrieveEnd - retrieveStart) + " ms");

            // 3. Doğrulama için birkaçını konsola yazdır
            System.out.println("\n--- Örnek kayıtlar (doğrulama) ---");
            for (int i = 0; i < 5; i++) {
                System.out.println(retrievedPeople[i]);
            }
            System.out.println(retrievedPeople[9999]);
        }
    }
}