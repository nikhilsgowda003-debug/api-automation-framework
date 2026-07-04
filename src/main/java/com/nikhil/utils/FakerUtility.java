package com.nikhil.utils;

import net.datafaker.Faker;

public class FakerUtility {

    private static final Faker faker = new Faker();

    public static String getTitle() {
        return faker.book().title();
    }

    public static String getBody() {
        return faker.lorem().paragraph();
    }

    public static int getUserId() {
        return faker.number().numberBetween(1, 10);
    }
}