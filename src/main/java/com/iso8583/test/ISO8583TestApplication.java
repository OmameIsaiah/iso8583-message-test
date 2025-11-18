package com.iso8583.test;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.packager.GenericPackager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.InputStream;

@SpringBootApplication
public class ISO8583TestApplication {

    public static void main(String[] args) throws ISOException {
        SpringApplication.run(ISO8583TestApplication.class, args);
        IsoTestUtils utils = new IsoTestUtils();
        utils.processMessage1();
        //utils.processMessage2();
    }
}
