package com.iso8583.test;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.packager.GenericPackager;

import java.io.InputStream;

public class IsoTestUtils {
    public void processMessage1() {
        try {
            // create generic packager
            InputStream inputStream = ISO8583TestApplication.class.getResourceAsStream("/fields.xml");
            GenericPackager packager = null;

            packager = new GenericPackager(inputStream);

            ISOMsg isoMsg = new ISOMsg();
            isoMsg.setPackager(packager);

            // set header
            isoMsg.setHeader("ISO1987".getBytes());

            // set MTI as financial
            isoMsg.setMTI("0200");

            // set data fields
            isoMsg.set(2, "5642570404782927");
            isoMsg.set(3, "011000");
            isoMsg.set(4, "78000");
            isoMsg.set(7, "1220145711");
            isoMsg.set(11, "101183");
            isoMsg.set(12, "145711");
            isoMsg.set(13, "1220");
            isoMsg.set(14, "2408");
            isoMsg.set(15, "1220");
            isoMsg.set(18, "6011");
            isoMsg.set(22, "051");
            isoMsg.set(25, "00");
            isoMsg.set(26, "04");
            isoMsg.set(28, "C00000000");
            isoMsg.set(30, "C00000000");
            isoMsg.set(32, "56445700");
            isoMsg.set(37, "567134101183");
            isoMsg.set(41, "N1742");
            isoMsg.set(42, "ATM004");
            isoMsg.set(43, "45 SR LEDERSHIP DUABANAT NUEVA ECIJAQ PH");
            isoMsg.set(49, "608");
            isoMsg.set(102, "970630181070041");
            isoMsg.set(120, "BRN015301213230443463");

            System.out.println("New ISO8583 message:\n" + new String(isoMsg.pack()));
            System.out.println("ISO 8583 message in XML format: ");
            isoMsg.dump(System.out, "");

            byte[] isoMsgArray = isoMsg.pack();
        } catch (ISOException e) {
            throw new RuntimeException(e);
        }
    }

    public void processMessage2() {
        try {
            // 1. Create an ISOMsg object
            ISOMsg isoMsg = new ISOMsg();

            // 2. Set the Message Type Indicator (MTI)
            isoMsg.setMTI("0200"); // Example: Financial Transaction Request

            // 3. Set various fields
            isoMsg.set(3, "530000"); // Processing Code
            isoMsg.set(4, "000000010000"); // Amount, Transaction (e.g., $100.00)
            isoMsg.set(11, "123456"); // System Trace Audit Number
            isoMsg.set(41, "12345678"); // Card Acceptor Terminal ID
            isoMsg.set(42, "MERCHANTNAME"); // Card Acceptor Name/Location

            // 4. (Optional) Set a header
            isoMsg.setHeader("ISO011000017".getBytes());

            // 5. Pack the message (if sending over a channel)
            // This requires a packager, e.g., GenericPackager
            InputStream inputStream = ISO8583TestApplication.class.getResourceAsStream("/fields.xml");
            GenericPackager packager = new GenericPackager(inputStream);
            isoMsg.setPackager(packager); // Replace with your packager XML
            System.out.println("New ISO8583 message:\n" + new String(isoMsg.pack()));
            byte[] packedMessage = isoMsg.pack();

            // 6. Dump the message to console for inspection
            System.out.println("---- ISO Message Details ----");
            isoMsg.dump(System.out, "");
            System.out.println("-----------------------------");

            // Example of accessing a field
            System.out.println("MTI: " + isoMsg.getMTI());
            System.out.println("Field 41: " + isoMsg.getString(41));

        } catch (ISOException e) {
            e.printStackTrace();
        }
    }
}
