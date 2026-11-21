package net.sourceforge.plantuml.randoop;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ErrorTest0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test1() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test1");
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet0 = new net.sourceforge.plantuml.tim.FunctionsSet();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        functionsSet0.executeEndfunction();
    }

    @Test
    public void test2() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test2");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.OPERATOR;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        java.lang.String str7 = jsonValue3.toString();
        net.sourceforge.plantuml.tim.expression.TValue tValue8 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue3);
        net.sourceforge.plantuml.tim.expression.Token token9 = new net.sourceforge.plantuml.tim.expression.Token("[]", tokenType1, jsonValue3);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        int int10 = token9.getPrecedence();
    }

    @Test
    public void test3() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test3");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = lineLocationImpl2.oneLineRead();
        net.sourceforge.plantuml.utils.LineLocation lineLocation5 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl6 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation5);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl7 = lineLocationImpl6.oneLineRead();
        int int8 = lineLocationImpl2.compareTo((net.sourceforge.plantuml.utils.LineLocation) lineLocationImpl7);
        org.junit.Assert.assertTrue("Contract failed: compareTo-equals on lineLocationImpl2 and lineLocationImpl6", (lineLocationImpl2.compareTo(lineLocationImpl6) == 0) == lineLocationImpl2.equals(lineLocationImpl6));
    }

    @Test
    public void test4() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test4");
        java.lang.String[] strArray0 = new java.lang.String[] {};
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.fromArray(strArray0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.removeFewChars(0);
    }

    @Test
    public void test5() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test5");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        java.lang.String str3 = lineLocationImpl2.toString();
        int int4 = lineLocationImpl2.getPosition();
        net.sourceforge.plantuml.utils.LineLocation lineLocation6 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl7 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation6);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl8 = lineLocationImpl7.oneLineRead();
        java.lang.String str9 = lineLocationImpl8.toString();
        int int10 = lineLocationImpl2.compareTo((net.sourceforge.plantuml.utils.LineLocation) lineLocationImpl8);
        org.junit.Assert.assertTrue("Contract failed: compareTo-equals on lineLocationImpl2 and lineLocationImpl7", (lineLocationImpl2.compareTo(lineLocationImpl7) == 0) == lineLocationImpl2.equals(lineLocationImpl7));
    }

    @Test
    public void test6() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test6");
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler0 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        net.sourceforge.plantuml.json.JsonObject jsonObject1 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject1.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean5 = jsonObject4.isEmpty();
        defaultHandler0.startObjectName(jsonObject4);
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler7 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        net.sourceforge.plantuml.json.JsonObject jsonObject8 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject11 = jsonObject8.add("CLOSE_PAREN_MATH{}", jsonValue10);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject16 = jsonObject13.add("CLOSE_PAREN_MATH{}", jsonValue15);
        net.sourceforge.plantuml.json.JsonObject jsonObject17 = jsonObject16.asObject();
        boolean boolean20 = jsonObject16.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject21 = jsonObject8.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject16);
        net.sourceforge.plantuml.json.JsonObject jsonObject24 = jsonObject16.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        net.sourceforge.plantuml.json.JsonObject jsonObject25 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject28 = jsonObject25.add("CLOSE_PAREN_MATH{}", jsonValue27);
        net.sourceforge.plantuml.json.JsonObject jsonObject29 = jsonObject24.deepMerge(jsonObject25);
        net.sourceforge.plantuml.json.JsonObject jsonObject32 = jsonObject29.add("[]", "ZP8A");
        defaultHandler7.startObjectName(jsonObject29);
        defaultHandler0.startObjectValue(jsonObject29, "XzJRQQ==");
        int[] intArray42 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray43 = net.sourceforge.plantuml.json.Json.array(intArray42);
        net.sourceforge.plantuml.json.JsonArray jsonArray46 = jsonArray43.set(1, (double) (short) 100);
        net.sourceforge.plantuml.json.JsonArray jsonArray48 = jsonArray43.add("\u9eff/10 []");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        defaultHandler0.endArrayValue(jsonArray43);
    }
}

