package com.br.brunomp57;

import com.br.brunomp57.services.AnagramCreateService;

public class Main {
    public static void main(String[] args) {

        AnagramCreateService service = new AnagramCreateService();

        System.out.println(service.create("{a,b,c}"));

    }
}