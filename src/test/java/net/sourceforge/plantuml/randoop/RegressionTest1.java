package net.sourceforge.plantuml.randoop;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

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
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test501");
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction0 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.builtin.Upper upper12 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray16 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet17 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean18 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet17, strArray16);
        boolean boolean19 = upper12.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean20 = lower4.canCover(100, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean21 = dollar2.canCover(1, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean22 = stringFunction0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet17);
        java.util.Set<java.lang.String> strSet24 = null;
        boolean boolean25 = stringFunction0.canCover((int) (short) 100, strSet24);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterWhile eaterWhile1 = new net.sourceforge.plantuml.tim.EaterWhile(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline3 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal5.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated7 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign8 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext9 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory10 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated11 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = jsonValue13.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue13);
        boolean boolean16 = jsonValue13.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue17 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue13);
        boolean boolean18 = tValue17.toBoolean();
        boolean boolean19 = tValue17.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = jsonValue21.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue21);
        boolean boolean24 = jsonValue21.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue25 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue21);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = jsonValue27.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue27);
        boolean boolean30 = jsonValue27.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue27);
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = tValue25.dividedBy(tValue31);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray33 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue17, tValue32 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList34 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean35 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList34, tValueArray33);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap36 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = leftAlign8.executeReturnFunction(tContext9, tMemory10, stringLocated11, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList34, strMap36);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap38 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = breakline3.executeReturnFunction(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5, stringLocated7, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList34, strMap38);
        tMemoryGlobal5.dumpDebug("[]");
        // The following exception was thrown during execution in test generation
        try {
            eaterWhile1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(tValue17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(tValue25);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(tValueArray33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertNotNull(tValue39);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
        net.sourceforge.plantuml.code.Transcoder transcoder0 = net.sourceforge.plantuml.code.TranscoderUtil.getDefaultTranscoder();
        org.junit.Assert.assertNotNull(transcoder0);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIfdef eaterIfdef1 = new net.sourceforge.plantuml.tim.EaterIfdef(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = eaterIfdef1.isTrue(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"String.length()\" because \"this.str\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Direction direction1 = net.sourceforge.plantuml.utils.Direction.lazzyValueOf("7aa78884d121601dfbd289d6c74fc19e3adf57bc19d01daef113f4700fa5bdb277246ed89361f66b56e4c1d83f811ea07d09145b21a34649a471eeeda9d92375");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: No enum constant net.sourceforge.plantuml.utils.Direction.7AA78884D121601DFBD289D6C74FC19E3ADF57BC19D01DAEF113F4700FA5BDB277246ED89361F66B56E4C1D83F811EA07D09145B21A34649A471EEEDA9D92375");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = eaterElseIf1.getStringLocated();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = eaterElseIf1.eatAndGetNumber();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(stringLocated2);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        net.sourceforge.plantuml.ebnf.UBrexCommandComment uBrexCommandComment0 = new net.sourceforge.plantuml.ebnf.UBrexCommandComment();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        net.sourceforge.plantuml.command.CommandControl commandControl4 = uBrexCommandComment0.isValid(blocLines2);
        boolean boolean5 = uBrexCommandComment0.syntaxWithFinalBracket();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + commandControl4 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl4.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
        java.lang.String[] strArray20 = new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration23 = null;
        net.sourceforge.plantuml.style.Style style24 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet25 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam26 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroup eTileRegexGroup27 = new net.sourceforge.plantuml.ebnf.ETileRegexGroup((java.util.List<java.lang.String>) strList21, fontConfiguration23, style24, hColorSet25, iSkinParam26);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic28 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileRegexGroup27.drawU(uGraphic28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines commandCommentMultilines0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines();
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf1 = null;
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines2 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor5 = blocLines4.iterator();
        boolean boolean6 = uBrexCommandEbnfMultilines2.isCommandForbidden(blocLines4);
        net.sourceforge.plantuml.command.ParserPass parserPass7 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult8 = commandCommentMultilines0.execute(pSystemEbnf1, blocLines4, parserPass7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: fromIndex(1) > toIndex(0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(stringLocatedItor5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
        java.lang.Exception exception0 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException1 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception0);
        java.lang.Exception exception2 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException3 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception2);
        noPlantumlCompressionException1.addSuppressed((java.lang.Throwable) noPlantumlCompressionException3);
        java.lang.Exception exception5 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException6 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception5);
        java.lang.Exception exception7 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException8 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception7);
        noPlantumlCompressionException6.addSuppressed((java.lang.Throwable) noPlantumlCompressionException8);
        java.lang.Exception exception10 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException11 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception10);
        java.lang.Exception exception12 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException13 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception12);
        noPlantumlCompressionException11.addSuppressed((java.lang.Throwable) noPlantumlCompressionException13);
        noPlantumlCompressionException8.addSuppressed((java.lang.Throwable) noPlantumlCompressionException11);
        noPlantumlCompressionException1.addSuppressed((java.lang.Throwable) noPlantumlCompressionException11);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        java.lang.String str1 = tokenStack0.toString();
        java.lang.String str2 = tokenStack0.toString();
        java.lang.String str3 = tokenStack0.toString();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[]" + "'", str1, "[]");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder0 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor1 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone2 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder3 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder0, stringCompressor1, (net.sourceforge.plantuml.code.Compression) compressionNone2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = transcoder3.decode("SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.lang.NullPointerException: Cannot invoke \"net.sourceforge.plantuml.code.URLEncoder.decode(String)\" because \"this.urlEncoder\" is null");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(transcoder3);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = jsonObject3.remove("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        int int9 = jsonObject6.getInt("Declaring an EBNF rule with 1 lines", (int) (short) 100);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonObject6);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        net.sourceforge.plantuml.json.JsonValue jsonValue0 = net.sourceforge.plantuml.json.Json.NULL;
        org.junit.Assert.assertNotNull(jsonValue0);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic8 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional6.drawU(uGraphic8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        long long4 = jsonValue1.asLong();
        boolean boolean5 = jsonValue1.isNull();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        boolean boolean4 = jsonValue2.isNull();
        boolean boolean5 = jsonValue2.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach7 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue2, codePosition6);
        // The following exception was thrown during execution in test generation
        try {
            executionContextForeach7.inc();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(executionContextForeach7);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterWhile eaterWhile1 = new net.sourceforge.plantuml.tim.EaterWhile(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TokenStack tokenStack2 = net.sourceforge.plantuml.tim.expression.TokenStack.eatUntilCloseParenthesisOrComma((net.sourceforge.plantuml.tim.Eater) eaterWhile1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind6 = eTileLookAheadOrBehind5.getShapeKind();
        org.junit.Assert.assertTrue("'" + uShapeKind6 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind6.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = jsonObject3.remove("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject3.add("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", jsonValue8);
        java.util.Iterator<net.sourceforge.plantuml.json.JsonObject.Member> memberItor10 = jsonObject3.iterator();
        int int11 = jsonObject3.size();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonObject6);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertNotNull(memberItor10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
        java.lang.Exception exception0 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException1 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception0);
        java.lang.String str2 = noPlantumlCompressionException1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "net.sourceforge.plantuml.code.NoPlantumlCompressionException" + "'", str2, "net.sourceforge.plantuml.code.NoPlantumlCompressionException");
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
        net.sourceforge.plantuml.tim.expression.TValue tValue1 = net.sourceforge.plantuml.tim.expression.TValue.fromString("PFy0");
        org.junit.Assert.assertNotNull(tValue1);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor0 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        java.lang.String str2 = diagramSourceCompressor0.decompress("QWRkaW5nIGFuIEVCTkYgZG9jdW1lbnRhdGlvbiBjb21tZW50IHdpdGggMSBsaW5lcyBvZiB0ZXh0");
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        java.lang.String str7 = net.sourceforge.plantuml.utils.SignatureUtils.toHexString(byteArray3);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.salting("Adding an EBNF documentation comment with 1 lines of text", byteArray3);
        java.lang.String str10 = net.sourceforge.plantuml.code.Upf9Decoder.decodeString(byteArray3, 2);
        java.lang.String str11 = net.sourceforge.plantuml.utils.SignatureUtils.toString(byteArray3);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "64ff" + "'", str7, "64ff");
        org.junit.Assert.assertNotNull(byteArray8);
// flaky "1) test524(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\u9eff" + "'", str10, "\u9eff");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "PFy0" + "'", str11, "PFy0");
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder3 = null;
        double double4 = eTileConcatenation0.getWidth(stringBounder3);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.ebnf.ETile eTile1 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind6 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile1, fontConfiguration2, style3, hColorSet4, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional8 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind6, iSkinParam7);
        eTileAlternation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional8);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic10 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileAlternation0.drawU(uGraphic10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
        net.sourceforge.plantuml.tim.builtin.Size size0 = new net.sourceforge.plantuml.tim.builtin.Size();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction2 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = stringFunction2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = size0.canCover((int) 'K', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie15 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated16 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline17 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext18 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal19 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean20 = tMemoryGlobal19.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign22 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext23 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory24 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated25 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = jsonValue27.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue27);
        boolean boolean30 = jsonValue27.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue27);
        boolean boolean32 = tValue31.toBoolean();
        boolean boolean33 = tValue31.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = jsonValue35.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue35);
        boolean boolean38 = jsonValue35.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue35);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue42 = jsonValue41.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue41);
        boolean boolean44 = jsonValue41.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue41);
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = tValue39.dividedBy(tValue45);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray47 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue31, tValue46 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList48 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean49 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, tValueArray47);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap50 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue51 = leftAlign22.executeReturnFunction(tContext23, tMemory24, stringLocated25, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap50);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap52 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue53 = breakline17.executeReturnFunction(tContext18, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal19, stringLocated21, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap52);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap54 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = size0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated16, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap54);
        net.sourceforge.plantuml.json.JsonValue jsonValue57 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = jsonValue57.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue57);
        boolean boolean60 = jsonValue57.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue57);
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        net.sourceforge.plantuml.tim.expression.TValue tValue68 = tValue61.dividedBy(tValue67);
        net.sourceforge.plantuml.json.JsonValue jsonValue70 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = jsonValue70.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue70);
        boolean boolean73 = jsonValue70.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue74 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue70);
        boolean boolean75 = tValue74.toBoolean();
        boolean boolean76 = tValue74.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = tValue67.equalsOperation(tValue74);
        net.sourceforge.plantuml.tim.expression.TValue tValue78 = tValue55.logicalOr(tValue67);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(trie15);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(jsonValue41);
        org.junit.Assert.assertNotNull(jsonValue42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(tValueArray47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(tValue51);
        org.junit.Assert.assertNotNull(tValue53);
        org.junit.Assert.assertNotNull(tValue55);
        org.junit.Assert.assertNotNull(jsonValue57);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertNotNull(tValue68);
        org.junit.Assert.assertNotNull(jsonValue70);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(tValue74);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(tValue78);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap7 = null;
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue9 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext10 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal11 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean12 = tMemoryGlobal11.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie13 = tMemoryGlobal11.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack14 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition15 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile16 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack14, codePosition15);
        tMemoryGlobal11.addWhile(executionContextWhile16);
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        net.sourceforge.plantuml.tim.builtin.IntVal intVal19 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext20 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory21 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated22 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature23 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext24 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal25 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean26 = tMemoryGlobal25.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie27 = tMemoryGlobal25.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack28 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition29 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile30 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack28, codePosition29);
        tMemoryGlobal25.addWhile(executionContextWhile30);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach32 = tMemoryGlobal25.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated33 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline34 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext35 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal36 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean37 = tMemoryGlobal36.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated38 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign39 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext40 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory41 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated42 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue44 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue45 = jsonValue44.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue44);
        boolean boolean47 = jsonValue44.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue44);
        boolean boolean49 = tValue48.toBoolean();
        boolean boolean50 = tValue48.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = jsonValue52.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue52);
        boolean boolean55 = jsonValue52.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue56 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue52);
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = jsonValue58.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue58);
        boolean boolean61 = jsonValue58.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue58);
        net.sourceforge.plantuml.tim.expression.TValue tValue63 = tValue56.dividedBy(tValue62);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray64 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue48, tValue63 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList65 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean66 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList65, tValueArray64);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap67 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue68 = leftAlign39.executeReturnFunction(tContext40, tMemory41, stringLocated42, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList65, strMap67);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap69 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = breakline34.executeReturnFunction(tContext35, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal36, stringLocated38, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList65, strMap69);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap71 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue72 = feature23.executeReturnFunction(tContext24, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal25, stringLocated33, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList65, strMap71);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap73 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue74 = intVal19.executeReturnFunction(tContext20, tMemory21, stringLocated22, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList65, strMap73);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap75 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = getVariableValue9.executeReturnFunction(tContext10, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal11, stringLocated18, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList65, strMap75);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile77 = tMemoryGlobal11.pollWhile();
        net.sourceforge.plantuml.tim.iterator.CodeIteratorSub codeIteratorSub78 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorSub(codeIterator0, strMap7, tContext8, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal11);
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(trie13);
        org.junit.Assert.assertNotNull(executionContextWhile16);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(trie27);
        org.junit.Assert.assertNotNull(executionContextWhile30);
        org.junit.Assert.assertNull(executionContextForeach32);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(jsonValue44);
        org.junit.Assert.assertNotNull(jsonValue45);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(tValue48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(tValue56);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertNotNull(tValue63);
        org.junit.Assert.assertNotNull(tValueArray64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(tValue68);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(tValue72);
        org.junit.Assert.assertNotNull(tValue74);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(executionContextWhile77);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getSignature("\u9eff");
// flaky "2) test529(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "bhaQ4VS7PZFbhuboLOj_Om00" + "'", str1, "bhaQ4VS7PZFbhuboLOj_Om00");
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
        byte[] byteArray1 = net.sourceforge.plantuml.code.Upf9Encoder.encodeChar('?');
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 63 });
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test531");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.SUBSTRACTION;
        int int1 = tokenOperator0.getPrecedence();
        org.junit.Assert.assertNotNull(tokenOperator0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 96 + "'", int1 == 96);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test532");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration6 = null;
        net.sourceforge.plantuml.style.Style style7 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet8 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam9 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot10 = new net.sourceforge.plantuml.ebnf.ETileNot(eTile0, fontConfiguration6, style7, hColorSet8, iSkinParam9);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder11 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double12 = eTileNot10.getH1(stringBounder11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test533");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isEndDirective("rr5nEOYOVfCnc0DZua69pW00");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test534");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw("\u9eff");
        char[] charArray4 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray1, (int) '0', 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray7 = net.sourceforge.plantuml.utils.Base64Coder.decode(charArray4, 0, (int) 'K');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Length of Base64 encoded input string is not a multiple of 4.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertNotNull(charArray4);
// flaky "3) test534(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertArrayEquals(charArray4, new char[] { 'f', 'Q', '=', '=' });
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test535");
        net.sourceforge.plantuml.tim.builtin.Breakline breakline0 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign2 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue4 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib6 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower8 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet12 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet12, strArray11);
        boolean boolean14 = lower8.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean15 = getStdlib6.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean16 = getVariableValue4.canCover((int) '4', (java.util.Set<java.lang.String>) strSet12);
        boolean boolean17 = leftAlign2.canCover(1048576, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean18 = breakline0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet12);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test536");
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet0 = new net.sourceforge.plantuml.tim.FunctionsSet();
        boolean boolean2 = functionsSet0.doesFunctionExist("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonValue6.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue6);
        boolean boolean9 = jsonValue6.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue10 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue6);
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue12);
        net.sourceforge.plantuml.tim.expression.TValue tValue17 = tValue10.dividedBy(tValue16);
        net.sourceforge.plantuml.json.JsonValue jsonValue19 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = jsonValue19.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue19);
        boolean boolean22 = jsonValue19.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue23 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue19);
        boolean boolean24 = tValue23.toBoolean();
        boolean boolean25 = tValue23.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue26 = tValue16.equalsOperation(tValue23);
        boolean boolean27 = tValue26.toBoolean();
        int int28 = tValue26.toInt();
        net.sourceforge.plantuml.tim.expression.Token token29 = tValue26.toToken();
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument30 = new net.sourceforge.plantuml.tim.TFunctionArgument("0", tValue26);
        net.sourceforge.plantuml.tim.TFunctionArgument[] tFunctionArgumentArray31 = new net.sourceforge.plantuml.tim.TFunctionArgument[] { tFunctionArgument30 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.TFunctionArgument> tFunctionArgumentList32 = new java.util.ArrayList<net.sourceforge.plantuml.tim.TFunctionArgument>();
        boolean boolean33 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.TFunctionArgument>) tFunctionArgumentList32, tFunctionArgumentArray31);
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType35 = net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION;
        net.sourceforge.plantuml.tim.TFunctionImpl tFunctionImpl36 = new net.sourceforge.plantuml.tim.TFunctionImpl("[]", (java.util.List<net.sourceforge.plantuml.tim.TFunctionArgument>) tFunctionArgumentList32, true, tFunctionType35);
        tFunctionImpl36.setLegacyDefinition("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        functionsSet0.addFunction((net.sourceforge.plantuml.tim.TFunction) tFunctionImpl36);
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType40 = tFunctionImpl36.getFunctionType();
        boolean boolean41 = tFunctionImpl36.hasBody();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(tValue10);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(tValue16);
        org.junit.Assert.assertNotNull(tValue17);
        org.junit.Assert.assertNotNull(jsonValue19);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(tValue23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
        org.junit.Assert.assertNotNull(token29);
        org.junit.Assert.assertNotNull(tFunctionArgumentArray31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + tFunctionType35 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION + "'", tFunctionType35.equals(net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION));
        org.junit.Assert.assertTrue("'" + tFunctionType40 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION + "'", tFunctionType40.equals(net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION));
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test537");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = jsonValue7.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue7);
        boolean boolean10 = jsonValue7.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue11 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue7);
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = tValue5.dividedBy(tValue11);
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        boolean boolean19 = tValue18.toBoolean();
        boolean boolean20 = tValue18.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue21 = tValue11.equalsOperation(tValue18);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = jsonValue23.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue23);
        boolean boolean26 = jsonValue23.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue27 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue23);
        boolean boolean28 = tValue27.toBoolean();
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign29 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext30 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory31 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated32 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = jsonValue34.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue34);
        boolean boolean37 = jsonValue34.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue34);
        boolean boolean39 = tValue38.toBoolean();
        boolean boolean40 = tValue38.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue42 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue43 = jsonValue42.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue42);
        boolean boolean45 = jsonValue42.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue42);
        net.sourceforge.plantuml.json.JsonValue jsonValue48 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue49 = jsonValue48.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue48);
        boolean boolean51 = jsonValue48.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue52 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue48);
        net.sourceforge.plantuml.tim.expression.TValue tValue53 = tValue46.dividedBy(tValue52);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray54 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue38, tValue53 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList55 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean56 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList55, tValueArray54);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap57 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = leftAlign29.executeReturnFunction(tContext30, tMemory31, stringLocated32, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList55, strMap57);
        net.sourceforge.plantuml.tim.expression.TValue tValue59 = tValue27.notEquals(tValue58);
        boolean boolean60 = tValue27.isNumber();
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = tValue11.greaterThanOrEquals(tValue27);
        java.lang.String str62 = tValue27.toString();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(tValue11);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(tValue21);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(tValue27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(jsonValue42);
        org.junit.Assert.assertNotNull(jsonValue43);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(jsonValue48);
        org.junit.Assert.assertNotNull(jsonValue49);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertNotNull(tValue52);
        org.junit.Assert.assertNotNull(tValue53);
        org.junit.Assert.assertNotNull(tValueArray54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(tValue59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "0" + "'", str62, "0");
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test538");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray8.add((double) (byte) 1);
        net.sourceforge.plantuml.json.JsonArray jsonArray12 = jsonArray8.add((long) 1);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertNotNull(jsonArray12);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test539");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic3 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional2.drawU(uGraphic3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test540");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition1 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile2 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack0, codePosition1);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition3 = executionContextWhile2.getStartWhile();
        java.lang.String str4 = executionContextWhile2.toString();
        org.junit.Assert.assertNotNull(executionContextWhile2);
        org.junit.Assert.assertNull(codePosition3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[] null" + "'", str4, "[] null");
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test541");
        double double4 = net.sourceforge.plantuml.utils.MathUtils.min((double) 94, (double) '?', (double) 94, (double) (-1.0f));
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + (-1.0d) + "'", double4 == (-1.0d));
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test542");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = jsonValue7.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue7);
        boolean boolean10 = jsonValue7.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue11 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue7);
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = tValue5.dividedBy(tValue11);
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        boolean boolean19 = tValue18.toBoolean();
        boolean boolean20 = tValue18.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue21 = tValue11.equalsOperation(tValue18);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = jsonValue23.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue23);
        boolean boolean26 = jsonValue23.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue27 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue23);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = jsonValue29.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue29);
        boolean boolean32 = jsonValue29.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue33 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue29);
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = tValue27.dividedBy(tValue33);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue37 = jsonValue36.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue36);
        boolean boolean39 = jsonValue36.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue36);
        boolean boolean41 = tValue40.toBoolean();
        boolean boolean42 = tValue40.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = tValue33.equalsOperation(tValue40);
        boolean boolean44 = tValue43.toBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = tValue18.dividedBy(tValue43);
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = tValue18.toJsonValue();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(tValue11);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(tValue21);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(tValue27);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(tValue33);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertNotNull(jsonValue37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(jsonValue46);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test543");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((float) 'a');
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test544");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.REPETITION_ZERO_OR_MORE;
        net.sourceforge.plantuml.ebnf.Token token2 = new net.sourceforge.plantuml.ebnf.Token(symbol0, "85e9d13c615f3114b3e467a327c15cf6");
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.REPETITION_ZERO_OR_MORE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.REPETITION_ZERO_OR_MORE));
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test545");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createSE((double) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test546");
        net.sourceforge.plantuml.code.deflate.OutputStreamProtected outputStreamProtected0 = new net.sourceforge.plantuml.code.deflate.OutputStreamProtected();
        byte[] byteArray1 = outputStreamProtected0.toByteArray();
        byte[] byteArray2 = outputStreamProtected0.toByteArray();
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test547");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        java.lang.String str6 = net.sourceforge.plantuml.utils.SignatureUtils.toHexString(byteArray2);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray8 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, 96);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "64ff" + "'", str6, "64ff");
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test548");
        net.sourceforge.plantuml.tim.builtin.GetJsonType getJsonType0 = new net.sourceforge.plantuml.tim.builtin.GetJsonType();
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test549");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack3 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition4 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile5 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack3, codePosition4);
        tMemoryGlobal0.addWhile(executionContextWhile5);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach7 = tMemoryGlobal0.peekForeach();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(executionContextWhile5);
        org.junit.Assert.assertNull(executionContextForeach7);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test550");
        java.lang.Exception exception0 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException1 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception0);
        java.lang.Throwable[] throwableArray2 = noPlantumlCompressionException1.getSuppressed();
        org.junit.Assert.assertNotNull(throwableArray2);
        org.junit.Assert.assertArrayEquals(throwableArray2, new java.lang.Throwable[] {});
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test551");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.readFrom("64ff");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.json.ParseException; message: Unexpected character at 1:3");
        } catch (net.sourceforge.plantuml.json.ParseException e) {
            // Expected exception.
        }
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test552");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = lineLocationImpl2.oneLineRead();
        java.lang.String str4 = lineLocationImpl3.toString();
        org.junit.Assert.assertNotNull(lineLocationImpl3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "64ff : 0" + "'", str4, "64ff : 0");
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test553");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray11 = jsonArray8.set((int) '!', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 33 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test554");
        net.sourceforge.plantuml.utils.Log.perflog("Declaring an EBNF rule with 1 lines");
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test555");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.COMMENT_ABOVE;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.COMMENT_ABOVE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.COMMENT_ABOVE));
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test556");
        net.sourceforge.plantuml.tim.builtin.Newline newline0 = new net.sourceforge.plantuml.tim.builtin.Newline();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray9 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = dollar2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = newline0.canCover(7, (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.builtin.SplitStrRegex splitStrRegex15 = new net.sourceforge.plantuml.tim.builtin.SplitStrRegex();
        java.lang.String[] strArray29 = new java.lang.String[] { "PFy0\n", "CLOSE_PAREN_MATH{}", "CLOSE_PAREN_MATH{}", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", "[]", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "85e9d13c615f3114b3e467a327c15cf6", "CLOSE_PAREN_MATH{}", "64ff", "#", "rr5nEOYOVfCnc0DZua69pW00", "Empty description" };
        java.util.LinkedHashSet<java.lang.String> strSet30 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean31 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet30, strArray29);
        boolean boolean32 = splitStrRegex15.canCover((int) (byte) 0, (java.util.Set<java.lang.String>) strSet30);
        boolean boolean33 = newline0.canCover(97, (java.util.Set<java.lang.String>) strSet30);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strArray29);
        org.junit.Assert.assertArrayEquals(strArray29, new java.lang.String[] { "PFy0\n", "CLOSE_PAREN_MATH{}", "CLOSE_PAREN_MATH{}", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", "[]", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "85e9d13c615f3114b3e467a327c15cf6", "CLOSE_PAREN_MATH{}", "64ff", "#", "rr5nEOYOVfCnc0DZua69pW00", "Empty description" });
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test557");
        net.sourceforge.plantuml.code.deflate.OutputStreamProtected outputStreamProtected0 = new net.sourceforge.plantuml.code.deflate.OutputStreamProtected();
        outputStreamProtected0.write((int) (short) 0);
        outputStreamProtected0.write((int) 'a');
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test558");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        boolean boolean9 = jsonArray8.isArray();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test559");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decode("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal character in Base64 encoded data.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test560");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((long) (short) 1);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test561");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        boolean boolean4 = jsonValue2.isNull();
        boolean boolean5 = jsonValue2.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach7 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue2, codePosition6);
        java.lang.String str8 = executionContextForeach7.getVarname();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(executionContextForeach7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test562");
        net.sourceforge.plantuml.utils.Log.header("OPEN_PAREN_MATH{#}");
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test563");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated5 = blocLines4.getFirst();
        net.sourceforge.plantuml.tim.EaterException eaterException6 = new net.sourceforge.plantuml.tim.EaterException("Adding an EBNF documentation comment with 1 lines of text", stringLocated5);
        net.sourceforge.plantuml.text.StringLocated stringLocated7 = eaterException6.getLocation();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(stringLocated5);
        org.junit.Assert.assertNotNull(stringLocated7);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test564");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING2;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING2 + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING2));
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test565");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIfdef eaterIfdef1 = new net.sourceforge.plantuml.tim.EaterIfdef(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.builtin.Strlen strlen3 = new net.sourceforge.plantuml.tim.builtin.Strlen();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal5.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie7 = tMemoryGlobal5.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack8 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition9 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile10 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack8, codePosition9);
        tMemoryGlobal5.addWhile(executionContextWhile10);
        net.sourceforge.plantuml.text.StringLocated stringLocated12 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline13 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext14 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal15 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean16 = tMemoryGlobal15.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated17 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign18 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = jsonValue23.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue23);
        boolean boolean26 = jsonValue23.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue27 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue23);
        boolean boolean28 = tValue27.toBoolean();
        boolean boolean29 = tValue27.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = jsonValue31.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue31);
        boolean boolean34 = jsonValue31.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue35 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue31);
        net.sourceforge.plantuml.json.JsonValue jsonValue37 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = jsonValue37.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue37);
        boolean boolean40 = jsonValue37.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue37);
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = tValue35.dividedBy(tValue41);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray43 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue27, tValue42 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList44 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean45 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList44, tValueArray43);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap46 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = leftAlign18.executeReturnFunction(tContext19, tMemory20, stringLocated21, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList44, strMap46);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap48 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = breakline13.executeReturnFunction(tContext14, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal15, stringLocated17, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList44, strMap48);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap50 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue51 = strlen3.executeReturnFunction(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5, stringLocated12, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList44, strMap50);
        // The following exception was thrown during execution in test generation
        try {
            eaterIfdef1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(executionContextWhile10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(tValue27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(tValue35);
        org.junit.Assert.assertNotNull(jsonValue37);
        org.junit.Assert.assertNotNull(jsonValue38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertNotNull(tValue42);
        org.junit.Assert.assertNotNull(tValueArray43);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertNotNull(tValue49);
        org.junit.Assert.assertNotNull(tValue51);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test566");
        net.sourceforge.plantuml.tim.StringEater stringEater1 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = stringEater1.getStringLocated();
        net.sourceforge.plantuml.tim.EaterIf eaterIf3 = new net.sourceforge.plantuml.tim.EaterIf(stringLocated2);
        net.sourceforge.plantuml.tim.EaterDeclareProcedure eaterDeclareProcedure4 = new net.sourceforge.plantuml.tim.EaterDeclareProcedure(stringLocated2);
        org.junit.Assert.assertNotNull(stringLocated2);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test567");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray8.add((double) (byte) 1);
        net.sourceforge.plantuml.json.JsonArray jsonArray12 = jsonArray10.add(7);
        java.util.Spliterator<net.sourceforge.plantuml.json.JsonValue> jsonValueSpliterator13 = jsonArray10.spliterator();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertNotNull(jsonArray12);
        org.junit.Assert.assertNotNull(jsonValueSpliterator13);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test568");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.CharInspector charInspector9 = blocLines8.inspectorWithNewlines();
        // The following exception was thrown during execution in test generation
        try {
            char char11 = charInspector9.peek((int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(charInspector9);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test569");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileOptional6.getWidth(stringBounder8);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder10 = null;
        net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D11 = eTileOptional6.calculateDimensionSlow(stringBounder10);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 30.0d + "'", double9 == 30.0d);
        org.junit.Assert.assertNotNull(xDimension2D11);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test570");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterDeclareReturnFunction eaterDeclareReturnFunction96 = new net.sourceforge.plantuml.tim.EaterDeclareReturnFunction(stringLocated20);
        net.sourceforge.plantuml.tim.TFunctionImpl tFunctionImpl97 = eaterDeclareReturnFunction96.getFunction();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
        org.junit.Assert.assertNull(tFunctionImpl97);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test571");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic15 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileNot14.drawU(uGraphic15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test572");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL_CLOSE;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL_CLOSE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL_CLOSE));
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test573");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = null;
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines4.add(stringLocated6);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated9 = blocLines4.getAt((int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 32 out of bounds for length 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines7);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test574");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.ebnf.ETile eTile1 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind6 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile1, fontConfiguration2, style3, hColorSet4, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional8 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind6, iSkinParam7);
        eTileAlternation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional8);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder10 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double11 = eTileAlternation0.getH2(stringBounder10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test575");
        long[] longArray2 = new long[] { (short) -1, ' ' };
        net.sourceforge.plantuml.json.JsonArray jsonArray3 = net.sourceforge.plantuml.json.Json.array(longArray2);
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] { (-1L), 32L });
        org.junit.Assert.assertNotNull(jsonArray3);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test576");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileAlternation0.getWidth(stringBounder1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 48.0d + "'", double2 == 48.0d);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test577");
        double double2 = net.sourceforge.plantuml.utils.MathUtils.min((double) '?', (double) (byte) 100);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 63.0d + "'", double2 == 63.0d);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test578");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = jsonValue7.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue7);
        boolean boolean10 = jsonValue7.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue11 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue7);
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = tValue5.dividedBy(tValue11);
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        boolean boolean19 = tValue18.toBoolean();
        boolean boolean20 = tValue18.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue21 = tValue11.equalsOperation(tValue18);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = jsonValue23.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue23);
        boolean boolean26 = jsonValue23.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue27 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue23);
        boolean boolean28 = tValue27.toBoolean();
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = jsonValue30.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue30);
        boolean boolean33 = jsonValue30.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue30);
        boolean boolean35 = tValue34.toBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = tValue27.notEquals(tValue34);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue37 = tValue21.dividedBy(tValue36);
            org.junit.Assert.fail("Expected exception of type java.lang.ArithmeticException; message: / by zero");
        } catch (java.lang.ArithmeticException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(tValue11);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(tValue21);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(tValue27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(tValue36);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test579");
        net.sourceforge.plantuml.code.TranscoderUtil transcoderUtil0 = new net.sourceforge.plantuml.code.TranscoderUtil();
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test580");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decode("\u9eff");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Length of Base64 encoded input string is not a multiple of 4.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test581");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Position position1 = net.sourceforge.plantuml.utils.Position.fromString("PFy0\n");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: No enum constant net.sourceforge.plantuml.utils.Position.PFY0?");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test582");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512Hex("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e" + "'", str1, "cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e");
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test583");
        net.sourceforge.plantuml.code.AsciiEncoderFinalZeros asciiEncoderFinalZeros0 = new net.sourceforge.plantuml.code.AsciiEncoderFinalZeros();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray7 = net.sourceforge.plantuml.code.ByteArray.from(byteArray3);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray3);
        java.lang.String str9 = asciiEncoderFinalZeros0.encode(byteArray8);
        byte[] byteArray12 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray15 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray12, (int) (byte) 0, 1);
        java.lang.String str16 = net.sourceforge.plantuml.utils.SignatureUtils.toHexString(byteArray12);
        java.lang.String str17 = asciiEncoderFinalZeros0.encode(byteArray12);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" + "'", str9, "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "64ff" + "'", str16, "64ff");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "PFy" + "'", str17, "PFy");
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test584");
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue0 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonValue6.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue6);
        boolean boolean9 = jsonValue6.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue10 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue6);
        boolean boolean11 = tValue10.toBoolean();
        boolean boolean12 = tValue10.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        boolean boolean38 = tValue37.toBoolean();
        boolean boolean39 = tValue37.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue30.equalsOperation(tValue37);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign41 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext42 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory43 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated44 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = jsonValue46.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue46);
        boolean boolean49 = jsonValue46.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue46);
        boolean boolean51 = tValue50.toBoolean();
        boolean boolean52 = tValue50.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue55 = jsonValue54.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue54);
        boolean boolean57 = jsonValue54.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue54);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = jsonValue60.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue60);
        boolean boolean63 = jsonValue60.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue60);
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = tValue58.dividedBy(tValue64);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray66 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue50, tValue65 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList67 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean68 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, tValueArray66);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap69 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = leftAlign41.executeReturnFunction(tContext42, tMemory43, stringLocated44, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, strMap69);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue73 = jsonValue72.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue72);
        boolean boolean75 = jsonValue72.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue72);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = jsonValue78.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue78);
        boolean boolean81 = jsonValue78.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue78);
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = tValue76.dividedBy(tValue82);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray84 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue10, tValue18, tValue30, tValue70, tValue83 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList85 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean86 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, tValueArray84);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap87 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue88 = setVariableValue0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated4, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, strMap87);
        net.sourceforge.plantuml.tim.expression.TValue tValue90 = net.sourceforge.plantuml.tim.expression.TValue.fromInt((int) (short) 1);
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = tValue88.logicalOr(tValue90);
        net.sourceforge.plantuml.json.JsonValue jsonValue93 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue94 = jsonValue93.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue93);
        boolean boolean96 = jsonValue93.isBoolean();
        java.lang.String str97 = jsonValue93.toString();
        net.sourceforge.plantuml.tim.expression.TValue tValue98 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue93);
        net.sourceforge.plantuml.tim.expression.TValue tValue99 = tValue91.lessThanOrEquals(tValue98);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(tValue10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertNotNull(jsonValue55);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(tValueArray66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertNotNull(jsonValue73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(tValueArray84);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertNotNull(tValue88);
        org.junit.Assert.assertNotNull(tValue90);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(jsonValue93);
        org.junit.Assert.assertNotNull(jsonValue94);
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
        org.junit.Assert.assertEquals("'" + str97 + "' != '" + "0" + "'", str97, "0");
        org.junit.Assert.assertNotNull(tValue98);
        org.junit.Assert.assertNotNull(tValue99);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test585");
        net.sourceforge.plantuml.tim.builtin.SplitStr splitStr0 = new net.sourceforge.plantuml.tim.builtin.SplitStr();
        net.sourceforge.plantuml.tim.builtin.Percent percent2 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib4 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower6 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = lower6.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = getStdlib4.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean14 = percent2.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey16 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        java.lang.String[] strArray24 = new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" };
        java.util.LinkedHashSet<java.lang.String> strSet25 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean26 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet25, strArray24);
        boolean boolean27 = getJsonKey16.canCover(94, (java.util.Set<java.lang.String>) strSet25);
        boolean boolean28 = percent2.canCover(94, (java.util.Set<java.lang.String>) strSet25);
        boolean boolean29 = splitStr0.canCover(0, (java.util.Set<java.lang.String>) strSet25);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertArrayEquals(strArray24, new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test586");
        net.sourceforge.plantuml.utils.BoyerMoore boyerMoore1 = new net.sourceforge.plantuml.utils.BoyerMoore("64ff : 0");
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test587");
        net.sourceforge.plantuml.code.TranscoderSmart transcoderSmart0 = new net.sourceforge.plantuml.code.TranscoderSmart();
        java.lang.String str2 = transcoderSmart0.encode("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = transcoderSmart0.decode("64ff");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: net.sourceforge.plantuml.code.NoPlantumlCompressionException: java.util.zip.ZipException: incorrect header check");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000" + "'", str2, "SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000");
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test588");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines3.expandsNewline(false);
        net.sourceforge.plantuml.command.CommandControl commandControl6 = commandCommentMultilines2_0.isValid(blocLines5);
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = blocLines8.removeEmptyLines();
        java.util.List<java.lang.String> strList10 = blocLines9.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines11 = blocLines9.eventuallyMoveBracket();
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor12 = blocLines11.iterator();
        net.sourceforge.plantuml.command.CommandControl commandControl13 = commandCommentMultilines2_0.isValid(blocLines11);
        net.sourceforge.plantuml.utils.BlocLines blocLines14 = blocLines11.eventuallyMoveBracket();
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertTrue("'" + commandControl6 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl6.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(strList10);
        org.junit.Assert.assertNotNull(blocLines11);
        org.junit.Assert.assertNotNull(stringLocatedItor12);
        org.junit.Assert.assertTrue("'" + commandControl13 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl13.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(blocLines14);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test589");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_3 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection4 = commandCommentMultilines2_3.mandatoryFirstTokensSlow();
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines6.expandsNewline(false);
        net.sourceforge.plantuml.command.CommandControl commandControl9 = commandCommentMultilines2_3.isValid(blocLines8);
        java.lang.String str10 = uBrexCommandEbnfMultilines0.explain(blocLines8);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(blocLines6);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertTrue("'" + commandControl9 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl9.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str10, "Declaring an EBNF rule with 1 lines");
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test590");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        net.sourceforge.plantuml.tim.expression.Token token6 = new net.sourceforge.plantuml.tim.expression.Token('#', tokenType1, jsonValue3);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.Token token7 = token6.muteToFunction();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: null");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test591");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack1 = tokenStack0.withoutSpace();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack2 = tokenStack1.withoutSpace();
        java.lang.String str3 = tokenStack2.toString();
        org.junit.Assert.assertNotNull(tokenStack1);
        org.junit.Assert.assertNotNull(tokenStack2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test592");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal0.areAllIfOk(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile7 = tMemoryGlobal0.peekWhile();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(executionContextWhile7);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test593");
        net.sourceforge.plantuml.ebnf.Symbol symbol1 = net.sourceforge.plantuml.ebnf.Symbol.ALTERNATION;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.preproc.ConfigurationStore<net.sourceforge.plantuml.preproc.OptionKey> optionKeyConfigurationStore6 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.ETileBox eTileBox7 = new net.sourceforge.plantuml.ebnf.ETileBox("XzJRQQ==", symbol1, fontConfiguration2, style3, hColorSet4, iSkinParam5, optionKeyConfigurationStore6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.ConfigurationStore.getValue(Object)\" because \"this.option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + symbol1 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.ALTERNATION + "'", symbol1.equals(net.sourceforge.plantuml.ebnf.Symbol.ALTERNATION));
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test594");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        net.sourceforge.plantuml.regex.Pattern2 pattern2_2 = commandCommentMultilines2_0.getEndPattern();
        net.sourceforge.plantuml.regex.Pattern2 pattern2_3 = commandCommentMultilines2_0.getEndPattern();
        boolean boolean4 = commandCommentMultilines2_0.syntaxWithFinalBracket();
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(pattern2_2);
        org.junit.Assert.assertNotNull(pattern2_3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test595");
        net.sourceforge.plantuml.tim.builtin.GetAllTheme getAllTheme0 = new net.sourceforge.plantuml.tim.builtin.GetAllTheme();
        net.sourceforge.plantuml.tim.builtin.Percent percent2 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib4 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower6 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = lower6.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = getStdlib4.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean14 = percent2.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean15 = getAllTheme0.canCover((-1), (java.util.Set<java.lang.String>) strSet10);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test596");
        net.sourceforge.plantuml.ebnf.ETileEmpty eTileEmpty0 = new net.sourceforge.plantuml.ebnf.ETileEmpty();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileEmpty0.getH2(stringBounder1);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic3 = null;
        eTileEmpty0.drawU(uGraphic3);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.geom.MinMax minMax6 = eTileEmpty0.getMinMax(stringBounder5);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: class net.sourceforge.plantuml.ebnf.ETileEmpty");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test597");
        java.lang.Exception exception0 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException1 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception0);
        java.lang.Exception exception2 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException3 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception2);
        noPlantumlCompressionException1.addSuppressed((java.lang.Throwable) noPlantumlCompressionException3);
        java.lang.Exception exception5 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException6 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception5);
        java.lang.Exception exception7 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException8 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception7);
        noPlantumlCompressionException6.addSuppressed((java.lang.Throwable) noPlantumlCompressionException8);
        noPlantumlCompressionException3.addSuppressed((java.lang.Throwable) noPlantumlCompressionException6);
        java.lang.Throwable[] throwableArray11 = noPlantumlCompressionException6.getSuppressed();
        org.junit.Assert.assertNotNull(throwableArray11);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test598");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal0.areAllIfOk(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf8 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        executionContextIf8.nowInElse();
        boolean boolean10 = executionContextIf8.hasBeenBurn();
        executionContextIf8.enteringElseIf();
        tMemoryGlobal0.addIf(executionContextIf8);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(executionContextIf8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test599");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject5 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject8 = jsonObject5.add("CLOSE_PAREN_MATH{}", jsonValue7);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject8.asObject();
        boolean boolean12 = jsonObject8.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = jsonObject0.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject8);
        net.sourceforge.plantuml.json.JsonObject jsonObject16 = jsonObject8.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        net.sourceforge.plantuml.json.JsonObject jsonObject17 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue19 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject20 = jsonObject17.add("CLOSE_PAREN_MATH{}", jsonValue19);
        net.sourceforge.plantuml.json.JsonObject jsonObject21 = jsonObject16.deepMerge(jsonObject17);
        boolean boolean22 = jsonObject21.isNull();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonObject8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(jsonObject13);
        org.junit.Assert.assertNotNull(jsonObject16);
        org.junit.Assert.assertNotNull(jsonValue19);
        org.junit.Assert.assertNotNull(jsonObject20);
        org.junit.Assert.assertNotNull(jsonObject21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test600");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines3.eventuallyMoveAllEmptyBracket();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
        org.junit.Assert.assertNotNull(blocLines5);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test601");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(true);
        executionContextIf1.nowInSomeElseIf();
        executionContextIf1.nowInSomeElseIf();
        org.junit.Assert.assertNotNull(executionContextIf1);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test602");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        boolean boolean6 = jsonValue4.isNull();
        boolean boolean7 = jsonValue4.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition8 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach9 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue4, codePosition8);
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = executionContextForeach9.getJsonValue();
        net.sourceforge.plantuml.json.JsonValue jsonValue11 = executionContextForeach9.getJsonValue();
        tMemoryGlobal0.addForeach(executionContextForeach9);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(executionContextForeach9);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertNotNull(jsonValue11);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test603");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines3.expandsNewline(false);
        net.sourceforge.plantuml.command.CommandControl commandControl6 = commandCommentMultilines2_0.isValid(blocLines5);
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = blocLines8.removeEmptyLines();
        java.util.List<java.lang.String> strList10 = blocLines9.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines11 = blocLines9.eventuallyMoveBracket();
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor12 = blocLines11.iterator();
        net.sourceforge.plantuml.command.CommandControl commandControl13 = commandCommentMultilines2_0.isValid(blocLines11);
        net.sourceforge.plantuml.utils.CharInspector charInspector14 = blocLines11.inspector();
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertTrue("'" + commandControl6 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl6.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(strList10);
        org.junit.Assert.assertNotNull(blocLines11);
        org.junit.Assert.assertNotNull(stringLocatedItor12);
        org.junit.Assert.assertTrue("'" + commandControl13 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl13.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(charInspector14);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test604");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue2);
        boolean boolean5 = jsonValue2.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue6 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue2);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = jsonValue8.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue8);
        boolean boolean11 = jsonValue8.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue8);
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = tValue6.dividedBy(tValue12);
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument14 = new net.sourceforge.plantuml.tim.TFunctionArgument("PFy0", tValue6);
        net.sourceforge.plantuml.tim.expression.TValue tValue15 = tFunctionArgument14.getOptionalDefaultValue();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = tFunctionArgument14.getOptionalDefaultValue();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(tValue6);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertNotNull(tValue15);
        org.junit.Assert.assertNotNull(tValue16);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test605");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        net.sourceforge.plantuml.json.JsonObject jsonObject7 = jsonObject3.add("64ff", (long) (byte) -1);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject7.remove("");
        net.sourceforge.plantuml.json.JsonObject jsonObject12 = jsonObject7.add("Adding an EBNF documentation comment with 1 lines of text", (int) (byte) 1);
        net.sourceforge.plantuml.json.JsonObject jsonObject15 = jsonObject7.add("64ff : 0", (float) '4');
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(jsonObject7);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertNotNull(jsonObject12);
        org.junit.Assert.assertNotNull(jsonObject15);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test606");
        java.io.InputStream inputStream0 = null;
        net.sourceforge.plantuml.utils.LineLocation lineLocation2 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation2);
        java.lang.String str4 = lineLocationImpl3.toString();
        int int5 = lineLocationImpl3.getPosition();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines6 = net.sourceforge.plantuml.utils.BlocLines.load(inputStream0, (net.sourceforge.plantuml.utils.LineLocation) lineLocationImpl3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "64ff : -1" + "'", str4, "64ff : -1");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test607");
        net.sourceforge.plantuml.tim.builtin.LogicalNand logicalNand0 = new net.sourceforge.plantuml.tim.builtin.LogicalNand();
        net.sourceforge.plantuml.tim.builtin.JsonSet jsonSet2 = new net.sourceforge.plantuml.tim.builtin.JsonSet();
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign4 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue6 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib8 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower10 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet14 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet14, strArray13);
        boolean boolean16 = lower10.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean17 = getStdlib8.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean18 = getVariableValue6.canCover((int) '4', (java.util.Set<java.lang.String>) strSet14);
        boolean boolean19 = leftAlign4.canCover(1048576, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean20 = jsonSet2.canCover(94, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean21 = logicalNand0.canCover((int) (byte) 10, (java.util.Set<java.lang.String>) strSet14);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test608");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines3 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = blocLines5.removeEmptyLines();
        boolean boolean7 = uBrexCommandEbnfMultilines3.isCommandForbidden(blocLines5);
        net.sourceforge.plantuml.command.CommandControl commandControl8 = uBrexCommandEbnfMultilines0.isValid(blocLines5);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + commandControl8 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl8.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test609");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        net.sourceforge.plantuml.json.JsonObject jsonObject7 = jsonObject3.add("64ff", (long) (byte) -1);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject7.remove("");
        boolean boolean10 = jsonObject7.isNumber();
        net.sourceforge.plantuml.json.JsonValue jsonValue11 = jsonObject7.cloneMe();
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(jsonObject7);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(jsonValue11);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test610");
        net.sourceforge.plantuml.utils.BoyerMoore boyerMoore1 = new net.sourceforge.plantuml.utils.BoyerMoore("_2QA");
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test611");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.SUBSTRACTION;
        java.lang.String str1 = tokenOperator0.getDisplay();
        org.junit.Assert.assertNotNull(tokenOperator0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\u2052" + "'", str1, "\u2052");
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test612");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Direction direction1 = net.sourceforge.plantuml.utils.Direction.lazzyValueOf("rr5nEOYOVfCnc0DZua69pW00");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: No enum constant net.sourceforge.plantuml.utils.Direction.RR5NEOYOVFCNC0DZUA69PW00");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test613");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getSignature("CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AhO4QShgD1CZzScdpMV1tW00" + "'", str1, "AhO4QShgD1CZzScdpMV1tW00");
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test614");
        net.sourceforge.plantuml.tim.TFunctionSignature tFunctionSignature2 = new net.sourceforge.plantuml.tim.TFunctionSignature("\u9eff", (int) (byte) 10);
        java.lang.String str3 = tFunctionSignature2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\u9eff/10 []" + "'", str3, "\u9eff/10 []");
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test615");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam0 = null;
        net.sourceforge.plantuml.preproc.ConfigurationStore<net.sourceforge.plantuml.preproc.OptionKey> optionKeyConfigurationStore1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.EbnfEngine ebnfEngine2 = new net.sourceforge.plantuml.ebnf.EbnfEngine(iSkinParam0, optionKeyConfigurationStore1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.style.ISkinParam.getCurrentStyleBuilder()\" because \"skinParam\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test616");
        net.sourceforge.plantuml.tim.builtin.Backslash backslash0 = new net.sourceforge.plantuml.tim.builtin.Backslash();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator2 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList3 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment4 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator2, stringLocatedList3);
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal6 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie7 = tMemoryGlobal6.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet8 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray9 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList10 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList10, stringLocatedArray9);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure12 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment4, tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, functionsSet8, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList10);
        net.sourceforge.plantuml.utils.BlocLines blocLines14 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines16 = blocLines14.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated17 = blocLines16.getFirst();
        net.sourceforge.plantuml.tim.builtin.IntVal intVal18 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature22 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext23 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal24 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean25 = tMemoryGlobal24.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie26 = tMemoryGlobal24.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack27 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition28 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile29 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack27, codePosition28);
        tMemoryGlobal24.addWhile(executionContextWhile29);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach31 = tMemoryGlobal24.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated32 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline33 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext34 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal35 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean36 = tMemoryGlobal35.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated37 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign38 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext39 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory40 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue43 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue44 = jsonValue43.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue43);
        boolean boolean46 = jsonValue43.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue43);
        boolean boolean48 = tValue47.toBoolean();
        boolean boolean49 = tValue47.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = jsonValue51.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue51);
        boolean boolean54 = jsonValue51.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue51);
        net.sourceforge.plantuml.json.JsonValue jsonValue57 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = jsonValue57.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue57);
        boolean boolean60 = jsonValue57.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue57);
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = tValue55.dividedBy(tValue61);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray63 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue47, tValue62 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList64 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean65 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, tValueArray63);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap66 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = leftAlign38.executeReturnFunction(tContext39, tMemory40, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap66);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap68 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = breakline33.executeReturnFunction(tContext34, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal35, stringLocated37, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap68);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap70 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = feature22.executeReturnFunction(tContext23, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal24, stringLocated32, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap72 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = intVal18.executeReturnFunction(tContext19, tMemory20, stringLocated21, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap72);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap74 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = backslash0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, stringLocated17, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap74);
        // The following exception was thrown during execution in test generation
        try {
            tMemoryGlobal6.removeVariable("");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(stringLocatedArray9);
        org.junit.Assert.assertArrayEquals(stringLocatedArray9, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(blocLines14);
        org.junit.Assert.assertNotNull(blocLines16);
        org.junit.Assert.assertNotNull(stringLocated17);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(trie26);
        org.junit.Assert.assertNotNull(executionContextWhile29);
        org.junit.Assert.assertNull(executionContextForeach31);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(jsonValue43);
        org.junit.Assert.assertNotNull(jsonValue44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(tValue55);
        org.junit.Assert.assertNotNull(jsonValue57);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertNotNull(tValueArray63);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(tValue75);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test617");
        net.sourceforge.plantuml.utils.BlocLines blocLines0 = net.sourceforge.plantuml.utils.BlocLines.create();
        org.junit.Assert.assertNotNull(blocLines0);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test618");
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue0 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.builtin.RetrieveProcedure retrieveProcedure2 = new net.sourceforge.plantuml.tim.builtin.RetrieveProcedure();
        net.sourceforge.plantuml.tim.builtin.Substr substr4 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent6 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib8 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower10 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet14 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet14, strArray13);
        boolean boolean16 = lower10.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean17 = getStdlib8.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean18 = percent6.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet14);
        boolean boolean19 = substr4.canCover(0, (java.util.Set<java.lang.String>) strSet14);
        boolean boolean20 = retrieveProcedure2.canCover((int) (short) -1, (java.util.Set<java.lang.String>) strSet14);
        net.sourceforge.plantuml.tim.builtin.Lighten lighten22 = new net.sourceforge.plantuml.tim.builtin.Lighten();
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey24 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        java.lang.String[] strArray32 = new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" };
        java.util.LinkedHashSet<java.lang.String> strSet33 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet33, strArray32);
        boolean boolean35 = getJsonKey24.canCover(94, (java.util.Set<java.lang.String>) strSet33);
        boolean boolean36 = lighten22.canCover((int) (byte) 100, (java.util.Set<java.lang.String>) strSet33);
        boolean boolean37 = retrieveProcedure2.canCover(94, (java.util.Set<java.lang.String>) strSet33);
        boolean boolean38 = getVariableValue0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet33);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strArray32);
        org.junit.Assert.assertArrayEquals(strArray32, new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test619");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject7 = jsonObject3.add("", (double) 0L);
        net.sourceforge.plantuml.json.JsonObject jsonObject8 = new net.sourceforge.plantuml.json.JsonObject(jsonObject3);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject8.asObject();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonObject7);
        org.junit.Assert.assertNotNull(jsonObject9);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test620");
        net.sourceforge.plantuml.tim.builtin.SplitStr splitStr0 = new net.sourceforge.plantuml.tim.builtin.SplitStr();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated3 = null;
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue4 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal6 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean7 = tMemoryGlobal6.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated8 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue11 = jsonValue10.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue10);
        boolean boolean13 = jsonValue10.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue14 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue10);
        boolean boolean15 = tValue14.toBoolean();
        boolean boolean16 = tValue14.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue18 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue19 = jsonValue18.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue18);
        boolean boolean21 = jsonValue18.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue22 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue18);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = jsonValue24.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue24);
        boolean boolean27 = jsonValue24.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue28 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue24);
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = jsonValue30.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue30);
        boolean boolean33 = jsonValue30.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue30);
        net.sourceforge.plantuml.tim.expression.TValue tValue35 = tValue28.dividedBy(tValue34);
        net.sourceforge.plantuml.json.JsonValue jsonValue37 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = jsonValue37.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue37);
        boolean boolean40 = jsonValue37.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue37);
        boolean boolean42 = tValue41.toBoolean();
        boolean boolean43 = tValue41.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = tValue34.equalsOperation(tValue41);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign45 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext46 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory47 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated48 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue50 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = jsonValue50.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue50);
        boolean boolean53 = jsonValue50.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue54 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue50);
        boolean boolean55 = tValue54.toBoolean();
        boolean boolean56 = tValue54.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = jsonValue58.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue58);
        boolean boolean61 = jsonValue58.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue58);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue65 = jsonValue64.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue64);
        boolean boolean67 = jsonValue64.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue68 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue64);
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = tValue62.dividedBy(tValue68);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray70 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue54, tValue69 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList71 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean72 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, tValueArray70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap73 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue74 = leftAlign45.executeReturnFunction(tContext46, tMemory47, stringLocated48, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap73);
        net.sourceforge.plantuml.json.JsonValue jsonValue76 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = jsonValue76.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue76);
        boolean boolean79 = jsonValue76.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue80 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue76);
        net.sourceforge.plantuml.json.JsonValue jsonValue82 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue83 = jsonValue82.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue82);
        boolean boolean85 = jsonValue82.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue86 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue82);
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = tValue80.dividedBy(tValue86);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray88 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue14, tValue22, tValue34, tValue74, tValue87 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList89 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean90 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList89, tValueArray88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap91 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue92 = setVariableValue4.executeReturnFunction(tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, stringLocated8, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList89, strMap91);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap93 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue94 = splitStr0.executeReturnFunction(tContext1, tMemory2, stringLocated3, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList89, strMap93);
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue96 = tValue94.logicalAnd(tValue95);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TValue.toBoolean()\" because \"v2\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertNotNull(jsonValue11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(tValue14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(jsonValue18);
        org.junit.Assert.assertNotNull(jsonValue19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(tValue22);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(tValue28);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(tValue35);
        org.junit.Assert.assertNotNull(jsonValue37);
        org.junit.Assert.assertNotNull(jsonValue38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertNotNull(jsonValue50);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(tValue54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertNotNull(jsonValue65);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertNotNull(tValue68);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValueArray70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertNotNull(tValue74);
        org.junit.Assert.assertNotNull(jsonValue76);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(tValue80);
        org.junit.Assert.assertNotNull(jsonValue82);
        org.junit.Assert.assertNotNull(jsonValue83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertNotNull(tValue86);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValueArray88);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
        org.junit.Assert.assertNotNull(tValue92);
        org.junit.Assert.assertNotNull(tValue94);
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test621");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterDeclareReturnFunction eaterDeclareReturnFunction96 = new net.sourceforge.plantuml.tim.EaterDeclareReturnFunction(stringLocated20);
        net.sourceforge.plantuml.tim.EaterDumpMemory eaterDumpMemory97 = new net.sourceforge.plantuml.tim.EaterDumpMemory(stringLocated20);
        net.sourceforge.plantuml.tim.EaterIfndef eaterIfndef98 = new net.sourceforge.plantuml.tim.EaterIfndef(stringLocated20);
        net.sourceforge.plantuml.tim.EaterLegacyDefine eaterLegacyDefine99 = new net.sourceforge.plantuml.tim.EaterLegacyDefine(stringLocated20);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test622");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.purge("2cGA");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "2cGA" + "'", str1, "2cGA");
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test623");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getMD5Hex("ZP8=\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4a2641dac6e4f6a252981eee1838e333" + "'", str1, "4a2641dac6e4f6a252981eee1838e333");
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test624");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = lineLocationImpl2.oneLineRead();
        int int4 = lineLocationImpl3.getPosition();
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl5 = lineLocationImpl3.oneLineRead();
        java.lang.String str6 = lineLocationImpl3.getDescription();
        org.junit.Assert.assertNotNull(lineLocationImpl3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(lineLocationImpl5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "64ff" + "'", str6, "64ff");
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test625");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal0.areAllIfOk(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
        tMemoryGlobal5.dumpDebug("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test626");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation3 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam4 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional5 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation3, iSkinParam4);
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore6 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation3);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation3);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic8 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileConcatenation3.drawU(uGraphic8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test627");
        net.sourceforge.plantuml.tim.builtin.Now now0 = new net.sourceforge.plantuml.tim.builtin.Now();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach4 = tMemoryGlobal2.pollForeach();
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines6.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = blocLines8.getFirst();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue10 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean13 = tMemoryGlobal12.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie14 = tMemoryGlobal12.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack15 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition16 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile17 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack15, codePosition16);
        tMemoryGlobal12.addWhile(executionContextWhile17);
        net.sourceforge.plantuml.text.StringLocated stringLocated19 = null;
        net.sourceforge.plantuml.tim.builtin.IntVal intVal20 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext21 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory22 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated23 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature24 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext25 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal26 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean27 = tMemoryGlobal26.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie28 = tMemoryGlobal26.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack29 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition30 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile31 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack29, codePosition30);
        tMemoryGlobal26.addWhile(executionContextWhile31);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach33 = tMemoryGlobal26.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated34 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline35 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext36 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal37 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean38 = tMemoryGlobal37.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated39 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign40 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext41 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory42 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated43 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue45 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = jsonValue45.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue45);
        boolean boolean48 = jsonValue45.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue45);
        boolean boolean50 = tValue49.toBoolean();
        boolean boolean51 = tValue49.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = jsonValue53.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue53);
        boolean boolean56 = jsonValue53.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue53);
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = jsonValue59.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue59);
        boolean boolean62 = jsonValue59.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue63 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue59);
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = tValue57.dividedBy(tValue63);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray65 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue49, tValue64 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList66 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean67 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, tValueArray65);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap68 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = leftAlign40.executeReturnFunction(tContext41, tMemory42, stringLocated43, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap68);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap70 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = breakline35.executeReturnFunction(tContext36, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal37, stringLocated39, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap72 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = feature24.executeReturnFunction(tContext25, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal26, stringLocated34, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap72);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap74 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = intVal20.executeReturnFunction(tContext21, tMemory22, stringLocated23, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap74);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap76 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = getVariableValue10.executeReturnFunction(tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, stringLocated19, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap76);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap78 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue79 = now0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated9, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap78);
        net.sourceforge.plantuml.tim.EaterFunctionCall eaterFunctionCall82 = new net.sourceforge.plantuml.tim.EaterFunctionCall(stringLocated9, true, true);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertNull(executionContextForeach4);
        org.junit.Assert.assertNotNull(blocLines6);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(stringLocated9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(trie14);
        org.junit.Assert.assertNotNull(executionContextWhile17);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(trie28);
        org.junit.Assert.assertNotNull(executionContextWhile31);
        org.junit.Assert.assertNull(executionContextForeach33);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(jsonValue45);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(tValue49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(tValue63);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValueArray65);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(tValue79);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test628");
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue7 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue3);
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = jsonValue9.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue9);
        boolean boolean12 = jsonValue9.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue9);
        net.sourceforge.plantuml.tim.expression.TValue tValue14 = tValue7.dividedBy(tValue13);
        net.sourceforge.plantuml.json.JsonValue jsonValue16 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue17 = jsonValue16.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue16);
        boolean boolean19 = jsonValue16.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue20 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue16);
        boolean boolean21 = tValue20.toBoolean();
        boolean boolean22 = tValue20.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue23 = tValue13.equalsOperation(tValue20);
        boolean boolean24 = tValue23.toBoolean();
        int int25 = tValue23.toInt();
        net.sourceforge.plantuml.tim.expression.Token token26 = tValue23.toToken();
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument27 = new net.sourceforge.plantuml.tim.TFunctionArgument("0", tValue23);
        net.sourceforge.plantuml.tim.TFunctionArgument[] tFunctionArgumentArray28 = new net.sourceforge.plantuml.tim.TFunctionArgument[] { tFunctionArgument27 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.TFunctionArgument> tFunctionArgumentList29 = new java.util.ArrayList<net.sourceforge.plantuml.tim.TFunctionArgument>();
        boolean boolean30 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.TFunctionArgument>) tFunctionArgumentList29, tFunctionArgumentArray28);
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType32 = net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION;
        net.sourceforge.plantuml.tim.TFunctionImpl tFunctionImpl33 = new net.sourceforge.plantuml.tim.TFunctionImpl("[]", (java.util.List<net.sourceforge.plantuml.tim.TFunctionArgument>) tFunctionArgumentList29, true, tFunctionType32);
        tFunctionImpl33.setLegacyDefinition("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        boolean boolean36 = tFunctionImpl33.doesContainReturn();
        net.sourceforge.plantuml.tim.builtin.Substr substr38 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent40 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib42 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower44 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray47 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet48 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean49 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet48, strArray47);
        boolean boolean50 = lower44.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet48);
        boolean boolean51 = getStdlib42.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet48);
        boolean boolean52 = percent40.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet48);
        boolean boolean53 = substr38.canCover(0, (java.util.Set<java.lang.String>) strSet48);
        boolean boolean54 = tFunctionImpl33.canCover((int) '4', (java.util.Set<java.lang.String>) strSet48);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(tValue7);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertNotNull(tValue14);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertNotNull(jsonValue17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(tValue20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(tValue23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 1 + "'", int25 == 1);
        org.junit.Assert.assertNotNull(token26);
        org.junit.Assert.assertNotNull(tFunctionArgumentArray28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + tFunctionType32 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION + "'", tFunctionType32.equals(net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION));
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(strArray47);
        org.junit.Assert.assertArrayEquals(strArray47, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test629");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.QUOTED_STRING;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.QUOTED_STRING + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.QUOTED_STRING));
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test630");
        java.lang.String[] strArray20 = new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration23 = null;
        net.sourceforge.plantuml.style.Style style24 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet25 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam26 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroup eTileRegexGroup27 = new net.sourceforge.plantuml.ebnf.ETileRegexGroup((java.util.List<java.lang.String>) strList21, fontConfiguration23, style24, hColorSet25, iSkinParam26);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation28 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder29 = null;
        double double30 = eTileConcatenation28.getWidth(stringBounder29);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind31 = eTileConcatenation28.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation32 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam33 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional34 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation32, iSkinParam33);
        eTileConcatenation28.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional34);
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) eTileConcatenation28);
        // The following exception was thrown during execution in test generation
        try {
            eTileRegexGroup27.push((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation28);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 0.0d + "'", double30 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind31 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind31.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test631");
        net.sourceforge.plantuml.tim.TrieImpl trieImpl0 = new net.sourceforge.plantuml.tim.TrieImpl();
        trieImpl0.add("hi!");
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test632");
        int int1 = net.sourceforge.plantuml.code.AsciiEncoder.decode6bit(' ');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test633");
        net.sourceforge.plantuml.nio.PathSystem pathSystem0 = null;
        net.sourceforge.plantuml.preproc.Defines defines1 = null;
        java.nio.charset.Charset charset2 = null;
        net.sourceforge.plantuml.DefinitionsContainer definitionsContainer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.TContext tContext4 = new net.sourceforge.plantuml.tim.TContext(pathSystem0, defines1, charset2, definitionsContainer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test634");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        java.util.List<net.sourceforge.plantuml.json.JsonValue> jsonValueList14 = jsonArray7.values();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray17 = jsonArray7.set(96, (double) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 96 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(jsonValueList14);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test635");
        boolean[] booleanArray1 = new boolean[] { true };
        net.sourceforge.plantuml.json.JsonArray jsonArray2 = net.sourceforge.plantuml.json.Json.array(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true });
        org.junit.Assert.assertNotNull(jsonArray2);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test636");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        net.sourceforge.plantuml.nio.PathSystem pathSystem3 = eaterTheme2.getNewImportedFiles();
        org.junit.Assert.assertNull(pathSystem3);
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test637");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip0 = new net.sourceforge.plantuml.code.CompressionGZip();
        byte[] byteArray2 = net.sourceforge.plantuml.code.Upf9Encoder.getBytes("OPEN_PAREN_MATH{#}");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = compressionGZip0.compress(byteArray2);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 79, (byte) 80, (byte) 69, (byte) 78, (byte) 95, (byte) 80, (byte) 65, (byte) 82, (byte) 69, (byte) 78, (byte) 95, (byte) 77, (byte) 65, (byte) 84, (byte) 72, (byte) 123, (byte) 35, (byte) 125 });
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test638");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.RealOrigin realOrigin3 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real5 = realOrigin3.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray6 = new net.sourceforge.plantuml.real.Real[] { realOrigin3 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList7 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList7, realArray6);
        net.sourceforge.plantuml.real.Real real9 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList7);
        net.sourceforge.plantuml.real.Real[] realArray10 = new net.sourceforge.plantuml.real.Real[] { real2, real9 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList11 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList11, realArray10);
        net.sourceforge.plantuml.real.Real real13 = net.sourceforge.plantuml.real.RealUtils.min((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList11);
        net.sourceforge.plantuml.real.Real real15 = real13.addFixed((double) 97);
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realOrigin3);
        org.junit.Assert.assertNotNull(real5);
        org.junit.Assert.assertNotNull(realArray6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(real9);
        org.junit.Assert.assertNotNull(realArray10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(real13);
        org.junit.Assert.assertNotNull(real15);
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test639");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack3 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition4 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile5 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack3, codePosition4);
        tMemoryGlobal0.addWhile(executionContextWhile5);
        executionContextWhile5.skipMe();
        boolean boolean8 = executionContextWhile5.isSkipMe();
        boolean boolean9 = executionContextWhile5.isSkipMe();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(executionContextWhile5);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test640");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie1 = tMemoryGlobal0.variablesNames3();
        tMemoryGlobal0.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf5 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        tMemoryGlobal0.addIf(executionContextIf5);
        tMemoryGlobal0.dumpDebug("rr5nEOYOVfCnc0DZua69pW00");
        java.util.Set<java.lang.String> strSet9 = tMemoryGlobal0.variablesNames();
        org.junit.Assert.assertNotNull(trie1);
        org.junit.Assert.assertNotNull(executionContextIf5);
        org.junit.Assert.assertNotNull(strSet9);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test641");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIf eaterIf1 = new net.sourceforge.plantuml.tim.EaterIf(stringLocated0);
        boolean boolean2 = eaterIf1.isTrue();
        boolean boolean3 = eaterIf1.isTrue();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test642");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder15 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double16 = eTileNot14.getH1(stringBounder15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test643");
        net.sourceforge.plantuml.tim.builtin.RandomFunction randomFunction0 = new net.sourceforge.plantuml.tim.builtin.RandomFunction();
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test644");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator2 = net.sourceforge.plantuml.tim.expression.TokenOperator.getTokenOperator('@', '@');
        org.junit.Assert.assertNull(tokenOperator2);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test645");
        net.sourceforge.plantuml.tim.builtin.Tabulation tabulation0 = new net.sourceforge.plantuml.tim.builtin.Tabulation();
        net.sourceforge.plantuml.tim.builtin.SplitStrRegex splitStrRegex2 = new net.sourceforge.plantuml.tim.builtin.SplitStrRegex();
        net.sourceforge.plantuml.tim.builtin.DateFunction dateFunction4 = new net.sourceforge.plantuml.tim.builtin.DateFunction();
        net.sourceforge.plantuml.tim.builtin.Upper upper6 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray10 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet11 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet11, strArray10);
        boolean boolean13 = upper6.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet11);
        boolean boolean14 = dateFunction4.canCover(1048576, (java.util.Set<java.lang.String>) strSet11);
        boolean boolean15 = splitStrRegex2.canCover((int) (short) 10, (java.util.Set<java.lang.String>) strSet11);
        boolean boolean16 = tabulation0.canCover((int) '?', (java.util.Set<java.lang.String>) strSet11);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test646");
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey0 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        java.lang.String[] strArray8 = new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" };
        java.util.LinkedHashSet<java.lang.String> strSet9 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet9, strArray8);
        boolean boolean11 = getJsonKey0.canCover(94, (java.util.Set<java.lang.String>) strSet9);
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType12 = getJsonKey0.getFunctionType();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + tFunctionType12 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION + "'", tFunctionType12.equals(net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION));
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test647");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray3 = new net.sourceforge.plantuml.real.Real[] { realOrigin0 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList4 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4, realArray3);
        net.sourceforge.plantuml.real.Real real6 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.Real real8 = real6.addFixed((double) 10L);
        double double9 = real8.getCurrentValue();
        net.sourceforge.plantuml.real.RealOrigin realOrigin10 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real12 = realOrigin10.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray13 = new net.sourceforge.plantuml.real.Real[] { realOrigin10 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList14 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList14, realArray13);
        net.sourceforge.plantuml.real.Real real16 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList14);
        net.sourceforge.plantuml.real.Real real18 = real16.addFixed((double) 10L);
        real16.printCreationStackTrace();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real20 = net.sourceforge.plantuml.real.RealUtils.middle(real8, real16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class net.sourceforge.plantuml.real.RealMax cannot be cast to class net.sourceforge.plantuml.real.RealMoveable (net.sourceforge.plantuml.real.RealMax and net.sourceforge.plantuml.real.RealMoveable are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realArray3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(real8);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 10.0d + "'", double9 == 10.0d);
        org.junit.Assert.assertNotNull(realOrigin10);
        org.junit.Assert.assertNotNull(real12);
        org.junit.Assert.assertNotNull(realArray13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(real16);
        org.junit.Assert.assertNotNull(real18);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test648");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue2);
        boolean boolean5 = jsonValue2.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue6 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue2);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = jsonValue8.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue8);
        boolean boolean11 = jsonValue8.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue8);
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = tValue6.dividedBy(tValue12);
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument14 = new net.sourceforge.plantuml.tim.TFunctionArgument("PFy0", tValue6);
        java.lang.String str15 = tFunctionArgument14.toString();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(tValue6);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "ARG:PFy0" + "'", str15, "ARG:PFy0");
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test649");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double9 = eTileLookAheadOrBehind5.getH1(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test650");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((long) (short) -1);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test651");
        java.lang.String str3 = net.sourceforge.plantuml.utils.I18n.getLocalizedValue("XzJRQQ==", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "XzJRQQ==");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "XzJRQQ==" + "'", str3, "XzJRQQ==");
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test652");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        commandCommentMultilines2_0.getPatternEndToto();
        net.sourceforge.plantuml.command.ParserPass parserPass2 = null;
        boolean boolean3 = commandCommentMultilines2_0.isEligibleFor(parserPass2);
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf4 = null;
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines6.removeEmptyLines();
        java.util.List<java.lang.String> strList8 = blocLines7.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator9 = blocLines7.spliterator();
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines7.eventuallyMoveBracket();
        net.sourceforge.plantuml.command.ParserPass parserPass11 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult12 = commandCommentMultilines2_0.execute(pSystemEbnf4, blocLines10, parserPass11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: fromIndex(1) > toIndex(0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(blocLines6);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(strList8);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator9);
        org.junit.Assert.assertNotNull(blocLines10);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test653");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        java.lang.String str3 = eaterTheme2.getName();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline5 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext6 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal7 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean8 = tMemoryGlobal7.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign10 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory12 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated13 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue16 = jsonValue15.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue15);
        boolean boolean18 = jsonValue15.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue19 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue15);
        boolean boolean20 = tValue19.toBoolean();
        boolean boolean21 = tValue19.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = jsonValue23.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue23);
        boolean boolean26 = jsonValue23.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue27 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue23);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = jsonValue29.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue29);
        boolean boolean32 = jsonValue29.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue33 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue29);
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = tValue27.dividedBy(tValue33);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray35 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue19, tValue34 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList36 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean37 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList36, tValueArray35);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap38 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = leftAlign10.executeReturnFunction(tContext11, tMemory12, stringLocated13, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList36, strMap38);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap40 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = breakline5.executeReturnFunction(tContext6, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7, stringLocated9, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList36, strMap40);
        java.util.Set<java.lang.String> strSet42 = tMemoryGlobal7.variablesNames();
        // The following exception was thrown during execution in test generation
        try {
            eaterTheme2.analyze(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(tValue27);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(tValue33);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(tValueArray35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertNotNull(strSet42);
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test654");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.tim.EaterForeach eaterForeach5 = new net.sourceforge.plantuml.tim.EaterForeach(stringLocated4);
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = eaterForeach5.getJsonValue();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
        org.junit.Assert.assertNull(jsonValue6);
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test655");
        net.sourceforge.plantuml.ebnf.UBrexCommandComment uBrexCommandComment0 = new net.sourceforge.plantuml.ebnf.UBrexCommandComment();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        net.sourceforge.plantuml.command.CommandControl commandControl4 = uBrexCommandComment0.isValid(blocLines2);
        java.util.Collection<java.lang.String> strCollection5 = uBrexCommandComment0.mandatoryFirstTokensFast();
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = uBrexCommandComment0.explain(blocLines6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.utils.BlocLines.size()\" because \"lines\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + commandControl4 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl4.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(strCollection5);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test656");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((long) (short) 100);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test657");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue2);
        boolean boolean5 = jsonValue2.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue6 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue2);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = jsonValue8.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue8);
        boolean boolean11 = jsonValue8.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue8);
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = tValue6.dividedBy(tValue12);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue16 = jsonValue15.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue15);
        boolean boolean18 = jsonValue15.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue19 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue15);
        boolean boolean20 = tValue19.toBoolean();
        boolean boolean21 = tValue19.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue22 = tValue12.equalsOperation(tValue19);
        boolean boolean23 = tValue22.toBoolean();
        int int24 = tValue22.toInt();
        net.sourceforge.plantuml.tim.expression.Token token25 = tValue22.toToken();
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument26 = new net.sourceforge.plantuml.tim.TFunctionArgument("0", tValue22);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = net.sourceforge.plantuml.json.JsonValue.valueOf(false);
        net.sourceforge.plantuml.tim.expression.TValue tValue29 = new net.sourceforge.plantuml.tim.expression.TValue(jsonValue28);
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = tValue22.lessThan(tValue29);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(tValue6);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(tValue22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 1 + "'", int24 == 1);
        org.junit.Assert.assertNotNull(token25);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertNotNull(tValue30);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test658");
        net.sourceforge.plantuml.utils.MyCollections myCollections0 = new net.sourceforge.plantuml.utils.MyCollections();
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test659");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = null;
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.TMemoryLocal tMemoryLocal2 = new net.sourceforge.plantuml.tim.TMemoryLocal(tMemoryGlobal0, strMap1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Map.size()\" because \"m\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test660");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip0 = new net.sourceforge.plantuml.code.CompressionGZip();
        net.sourceforge.plantuml.code.AsciiEncoderFinalZeros asciiEncoderFinalZeros1 = new net.sourceforge.plantuml.code.AsciiEncoderFinalZeros();
        byte[] byteArray4 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray7 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray4, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray8 = net.sourceforge.plantuml.code.ByteArray.from(byteArray4);
        byte[] byteArray9 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray4);
        java.lang.String str10 = asciiEncoderFinalZeros1.encode(byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray11 = compressionGZip0.compress(byteArray9);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" + "'", str10, "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test661");
        net.sourceforge.plantuml.tim.builtin.Upper upper0 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet5 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean6 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet5, strArray4);
        boolean boolean7 = upper0.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet5);
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal9 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf10 = tMemoryGlobal9.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated11 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign12 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory14 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated15 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue17 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue18 = jsonValue17.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue17);
        boolean boolean20 = jsonValue17.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue21 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue17);
        boolean boolean22 = tValue21.toBoolean();
        boolean boolean23 = tValue21.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = jsonValue25.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue25);
        boolean boolean28 = jsonValue25.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue29 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue25);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = jsonValue31.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue31);
        boolean boolean34 = jsonValue31.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue35 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue31);
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = tValue29.dividedBy(tValue35);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray37 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue21, tValue36 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList38 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean39 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList38, tValueArray37);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap40 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = leftAlign12.executeReturnFunction(tContext13, tMemory14, stringLocated15, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList38, strMap40);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap42 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = upper0.executeReturnFunction(tContext8, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal9, stringLocated11, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList38, strMap42);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile44 = tMemoryGlobal9.pollWhile();
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = tMemoryGlobal9.getVariable("[]");
        tMemoryGlobal9.removeVariable("\u9eff");
        net.sourceforge.plantuml.tim.Trie trie49 = tMemoryGlobal9.variablesNames3();
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = jsonValue52.cloneMe();
        boolean boolean54 = jsonValue52.isNull();
        boolean boolean55 = jsonValue52.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition56 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach57 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue52, codePosition56);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition58 = executionContextForeach57.getStartForeach();
        tMemoryGlobal9.addForeach(executionContextForeach57);
        boolean boolean60 = executionContextForeach57.isSkipMe();
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(executionContextIf10);
        org.junit.Assert.assertNotNull(jsonValue17);
        org.junit.Assert.assertNotNull(jsonValue18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(tValue21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(tValue29);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(tValue35);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValueArray37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertNull(executionContextWhile44);
        org.junit.Assert.assertNull(tValue46);
        org.junit.Assert.assertNotNull(trie49);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(executionContextForeach57);
        org.junit.Assert.assertNull(codePosition58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test662");
        net.sourceforge.plantuml.code.CompressionNone compressionNone0 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray5 = compressionNone0.compress(byteArray4);
        byte[] byteArray7 = net.sourceforge.plantuml.code.Upf9Encoder.getBytes("OPEN_PAREN_MATH{#}");
        net.sourceforge.plantuml.code.ByteArray byteArray8 = compressionNone0.decompress(byteArray7);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 79, (byte) 80, (byte) 69, (byte) 78, (byte) 95, (byte) 80, (byte) 65, (byte) 82, (byte) 69, (byte) 78, (byte) 95, (byte) 77, (byte) 65, (byte) 84, (byte) 72, (byte) 123, (byte) 35, (byte) 125 });
        org.junit.Assert.assertNotNull(byteArray8);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test663");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = lineLocationImpl2.oneLineRead();
        int int4 = lineLocationImpl3.getPosition();
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl5 = lineLocationImpl3.oneLineRead();
        java.lang.String str6 = lineLocationImpl3.toString();
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl7 = lineLocationImpl3.oneLineRead();
        org.junit.Assert.assertNotNull(lineLocationImpl3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(lineLocationImpl5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "64ff : 0" + "'", str6, "64ff : 0");
        org.junit.Assert.assertNotNull(lineLocationImpl7);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test664");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder15 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double16 = eTileLookAheadOrBehind5.getH1(stringBounder15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test665");
        net.sourceforge.plantuml.code.TranscoderSmart transcoderSmart0 = new net.sourceforge.plantuml.code.TranscoderSmart();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = transcoderSmart0.decode("NjRmZg==");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: net.sourceforge.plantuml.code.NoPlantumlCompressionException: java.util.zip.ZipException: incorrect header check");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test666");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator4 = blocLines2.spliterator();
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = blocLines2.trimSmart((int) (short) 0);
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines2.eventuallyMoveBracket();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator4);
        org.junit.Assert.assertNotNull(blocLines6);
        org.junit.Assert.assertNotNull(blocLines7);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test667");
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue0 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonValue6.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue6);
        boolean boolean9 = jsonValue6.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue10 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue6);
        boolean boolean11 = tValue10.toBoolean();
        boolean boolean12 = tValue10.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        boolean boolean38 = tValue37.toBoolean();
        boolean boolean39 = tValue37.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue30.equalsOperation(tValue37);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign41 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext42 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory43 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated44 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = jsonValue46.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue46);
        boolean boolean49 = jsonValue46.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue46);
        boolean boolean51 = tValue50.toBoolean();
        boolean boolean52 = tValue50.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue55 = jsonValue54.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue54);
        boolean boolean57 = jsonValue54.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue54);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = jsonValue60.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue60);
        boolean boolean63 = jsonValue60.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue60);
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = tValue58.dividedBy(tValue64);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray66 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue50, tValue65 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList67 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean68 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, tValueArray66);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap69 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = leftAlign41.executeReturnFunction(tContext42, tMemory43, stringLocated44, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, strMap69);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue73 = jsonValue72.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue72);
        boolean boolean75 = jsonValue72.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue72);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = jsonValue78.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue78);
        boolean boolean81 = jsonValue78.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue78);
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = tValue76.dividedBy(tValue82);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray84 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue10, tValue18, tValue30, tValue70, tValue83 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList85 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean86 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, tValueArray84);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap87 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue88 = setVariableValue0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated4, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, strMap87);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach89 = null;
        tMemoryGlobal2.addForeach(executionContextForeach89);
        java.util.Set<java.lang.String> strSet91 = tMemoryGlobal2.variablesNames();
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = tMemoryGlobal2.getVariable("XzJRQQ==");
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach94 = tMemoryGlobal2.pollForeach();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(tValue10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertNotNull(jsonValue55);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(tValueArray66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertNotNull(jsonValue73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(tValueArray84);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertNotNull(tValue88);
        org.junit.Assert.assertNotNull(strSet91);
        org.junit.Assert.assertNull(tValue93);
        org.junit.Assert.assertNull(executionContextForeach94);
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test668");
        net.sourceforge.plantuml.tim.StringEater stringEater1 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = stringEater1.getStringLocated();
        net.sourceforge.plantuml.tim.EaterIf eaterIf3 = new net.sourceforge.plantuml.tim.EaterIf(stringLocated2);
        boolean boolean4 = eaterIf3.isTrue();
        org.junit.Assert.assertNotNull(stringLocated2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test669");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        java.lang.Object obj5 = null;
        boolean boolean6 = jsonObject3.equals(obj5);
        boolean boolean7 = jsonObject3.isArray();
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = jsonObject3.add("_2QA", (float) 2);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = jsonObject10.add("PFy0", (float) '#');
        net.sourceforge.plantuml.json.JsonObject jsonObject16 = jsonObject13.add("cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e", "ZP8=\n");
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(jsonObject10);
        org.junit.Assert.assertNotNull(jsonObject13);
        org.junit.Assert.assertNotNull(jsonObject16);
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test670");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray7.set(1, (double) (short) 100);
        net.sourceforge.plantuml.json.JsonArray jsonArray12 = jsonArray7.add("\u9eff/10 []");
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertNotNull(jsonArray12);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test671");
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet0 = new net.sourceforge.plantuml.tim.FunctionsSet();
        net.sourceforge.plantuml.tim.builtin.DateFunction dateFunction1 = new net.sourceforge.plantuml.tim.builtin.DateFunction();
        net.sourceforge.plantuml.tim.builtin.Upper upper3 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray7 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = upper3.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = dateFunction1.canCover(1048576, (java.util.Set<java.lang.String>) strSet8);
        functionsSet0.addFunction((net.sourceforge.plantuml.tim.TFunction) dateFunction1);
        java.lang.Iterable<net.sourceforge.plantuml.tim.TFunction> tFunctionIterable14 = functionsSet0.getFunctionsByName("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(tFunctionIterable14);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test672");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue2);
        boolean boolean5 = jsonValue2.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue6 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue2);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = jsonValue8.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue8);
        boolean boolean11 = jsonValue8.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue8);
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = tValue6.dividedBy(tValue12);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue16 = jsonValue15.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue15);
        boolean boolean18 = jsonValue15.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue19 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue15);
        boolean boolean20 = tValue19.toBoolean();
        boolean boolean21 = tValue19.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue22 = tValue12.equalsOperation(tValue19);
        boolean boolean23 = tValue22.toBoolean();
        int int24 = tValue22.toInt();
        net.sourceforge.plantuml.tim.expression.Token token25 = tValue22.toToken();
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument26 = new net.sourceforge.plantuml.tim.TFunctionArgument("0", tValue22);
        boolean boolean27 = tValue22.isNumber();
        int int28 = tValue22.toInt();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(tValue6);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(tValue22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 1 + "'", int24 == 1);
        org.junit.Assert.assertNotNull(token25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test673");
        java.io.InputStream inputStream0 = null;
        net.sourceforge.plantuml.utils.LineLocation lineLocation2 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation2);
        java.lang.String str4 = lineLocationImpl3.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines5 = net.sourceforge.plantuml.utils.BlocLines.load(inputStream0, (net.sourceforge.plantuml.utils.LineLocation) lineLocationImpl3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "64ff" + "'", str4, "64ff");
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test674");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex1 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor2 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder3 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor4 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone5 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder6 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder3, stringCompressor4, (net.sourceforge.plantuml.code.Compression) compressionNone5);
        net.sourceforge.plantuml.code.CompressionNone compressionNone8 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray13 = compressionNone8.compress(byteArray12);
        byte[] byteArray14 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray13);
        net.sourceforge.plantuml.code.ByteArray byteArray15 = compressionNone5.decompress(byteArray13);
        net.sourceforge.plantuml.code.Transcoder transcoder16 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex1, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor2, (net.sourceforge.plantuml.code.Compression) compressionNone5);
        java.lang.String str18 = diagramSourceCompressor2.compress("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str20 = diagramSourceCompressor2.decompress("");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip21 = new net.sourceforge.plantuml.code.CompressionGZip();
        net.sourceforge.plantuml.code.Transcoder transcoder22 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex0, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor2, (net.sourceforge.plantuml.code.Compression) compressionGZip21);
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray28 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray25, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray29 = net.sourceforge.plantuml.code.ByteArray.from(byteArray25);
        byte[] byteArray30 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray25);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = compressionGZip21.compress(byteArray25);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(transcoder6);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertNotNull(transcoder16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str18, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNotNull(transcoder22);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray28);
        org.junit.Assert.assertArrayEquals(charArray28, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertNotNull(byteArray30);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test675");
        net.sourceforge.plantuml.tim.builtin.LogicalOr logicalOr0 = new net.sourceforge.plantuml.tim.builtin.LogicalOr();
        net.sourceforge.plantuml.tim.builtin.IntVal intVal2 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar4 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray11 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet12 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet12, strArray11);
        boolean boolean14 = dollar4.canCover((int) '4', (java.util.Set<java.lang.String>) strSet12);
        boolean boolean15 = intVal2.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet12);
        boolean boolean16 = logicalOr0.canCover(96, (java.util.Set<java.lang.String>) strSet12);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test676");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterFunctionCall eaterFunctionCall98 = new net.sourceforge.plantuml.tim.EaterFunctionCall(stringLocated20, true, true);
        net.sourceforge.plantuml.tim.EaterInclude eaterInclude99 = new net.sourceforge.plantuml.tim.EaterInclude(stringLocated20);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test677");
        net.sourceforge.plantuml.code.TranscoderSmart transcoderSmart0 = new net.sourceforge.plantuml.code.TranscoderSmart();
        java.lang.String str2 = transcoderSmart0.encode("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        java.lang.String str4 = transcoderSmart0.encode("64ff : 0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000" + "'", str2, "SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "CpD9IrEmKZ000000" + "'", str4, "CpD9IrEmKZ000000");
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test678");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = jsonObject3.set("7aa78884d121601dfbd289d6c74fc19e3adf57bc19d01daef113f4700fa5bdb277246ed89361f66b56e4c1d83f811ea07d09145b21a34649a471eeeda9d92375", "CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject6);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test679");
        net.sourceforge.plantuml.tim.builtin.Feature feature0 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie4 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack5 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile7 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack5, codePosition6);
        tMemoryGlobal2.addWhile(executionContextWhile7);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach9 = tMemoryGlobal2.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated10 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline11 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext12 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal13 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean14 = tMemoryGlobal13.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated15 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign16 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext17 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory18 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated19 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = jsonValue21.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue21);
        boolean boolean24 = jsonValue21.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue25 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue21);
        boolean boolean26 = tValue25.toBoolean();
        boolean boolean27 = tValue25.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = jsonValue29.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue29);
        boolean boolean32 = jsonValue29.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue33 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue29);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = jsonValue35.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue35);
        boolean boolean38 = jsonValue35.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue35);
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue33.dividedBy(tValue39);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray41 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue25, tValue40 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList42 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean43 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList42, tValueArray41);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap44 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = leftAlign16.executeReturnFunction(tContext17, tMemory18, stringLocated19, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList42, strMap44);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap46 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = breakline11.executeReturnFunction(tContext12, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal13, stringLocated15, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList42, strMap46);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap48 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = feature0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList42, strMap48);
        net.sourceforge.plantuml.tim.builtin.JsonSet jsonSet51 = new net.sourceforge.plantuml.tim.builtin.JsonSet();
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign53 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue55 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib57 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower59 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray62 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet63 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean64 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet63, strArray62);
        boolean boolean65 = lower59.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet63);
        boolean boolean66 = getStdlib57.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet63);
        boolean boolean67 = getVariableValue55.canCover((int) '4', (java.util.Set<java.lang.String>) strSet63);
        boolean boolean68 = leftAlign53.canCover(1048576, (java.util.Set<java.lang.String>) strSet63);
        boolean boolean69 = jsonSet51.canCover(94, (java.util.Set<java.lang.String>) strSet63);
        boolean boolean70 = feature0.canCover(1048576, (java.util.Set<java.lang.String>) strSet63);
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey72 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        java.lang.String[] strArray80 = new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" };
        java.util.LinkedHashSet<java.lang.String> strSet81 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean82 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet81, strArray80);
        boolean boolean83 = getJsonKey72.canCover(94, (java.util.Set<java.lang.String>) strSet81);
        net.sourceforge.plantuml.tim.builtin.Lower lower85 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray88 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet89 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean90 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet89, strArray88);
        boolean boolean91 = lower85.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet89);
        boolean boolean92 = getJsonKey72.canCover((int) '0', (java.util.Set<java.lang.String>) strSet89);
        boolean boolean93 = feature0.canCover(97, (java.util.Set<java.lang.String>) strSet89);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(trie4);
        org.junit.Assert.assertNotNull(executionContextWhile7);
        org.junit.Assert.assertNull(executionContextForeach9);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(tValue25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(tValue33);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(tValueArray41);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertNotNull(tValue49);
        org.junit.Assert.assertNotNull(strArray62);
        org.junit.Assert.assertArrayEquals(strArray62, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(strArray80);
        org.junit.Assert.assertArrayEquals(strArray80, new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" });
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertNotNull(strArray88);
        org.junit.Assert.assertArrayEquals(strArray88, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test680");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        java.util.Collection<java.lang.String> strCollection2 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        java.util.Collection<java.lang.String> strCollection3 = commandCommentMultilines2_0.mandatoryFirstTokensFast();
        net.sourceforge.plantuml.regex.Pattern2 pattern2_4 = commandCommentMultilines2_0.getEndPattern();
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNotNull(pattern2_4);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test681");
        net.sourceforge.plantuml.code.CompressionHuffman compressionHuffman0 = new net.sourceforge.plantuml.code.CompressionHuffman();
        net.sourceforge.plantuml.code.AsciiEncoderFinalZeros asciiEncoderFinalZeros1 = new net.sourceforge.plantuml.code.AsciiEncoderFinalZeros();
        byte[] byteArray4 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray7 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray4, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray8 = net.sourceforge.plantuml.code.ByteArray.from(byteArray4);
        byte[] byteArray9 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray4);
        java.lang.String str10 = asciiEncoderFinalZeros1.encode(byteArray9);
        net.sourceforge.plantuml.code.CompressionNone compressionNone11 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray15 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray16 = compressionNone11.compress(byteArray15);
        java.lang.String str17 = asciiEncoderFinalZeros1.encode(byteArray16);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray18 = compressionHuffman0.decompress(byteArray16);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.util.zip.ZipException: incorrect header check");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" + "'", str10, "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "2cGA" + "'", str17, "2cGA");
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test682");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE_arrow((double) (short) 10);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test683");
        net.sourceforge.plantuml.tim.TFunctionSignature tFunctionSignature2 = new net.sourceforge.plantuml.tim.TFunctionSignature("\u9eff", (int) (byte) 10);
        java.lang.String str3 = tFunctionSignature2.getFunctionName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\u9eff" + "'", str3, "\u9eff");
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test684");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) eTileConcatenation0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        double double10 = eTileConcatenation0.getH2(stringBounder9);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder11 = null;
        double double12 = eTileConcatenation0.getH2(stringBounder11);
        net.sourceforge.plantuml.ebnf.ETile eTile13 = eTileConcatenation0.getFirst();
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 0.0d + "'", double10 == 0.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertNotNull(eTile13);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test685");
        net.sourceforge.plantuml.tim.builtin.Now now0 = new net.sourceforge.plantuml.tim.builtin.Now();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = now0.canCover(0, (java.util.Set<java.lang.String>) strSet8);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test686");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocation lineLocation3 = lineLocationImpl2.getParent();
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl4 = lineLocationImpl2.oneLineRead();
        org.junit.Assert.assertNull(lineLocation3);
        org.junit.Assert.assertNotNull(lineLocationImpl4);
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test687");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Position position1 = net.sourceforge.plantuml.utils.Position.fromString("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: No enum constant net.sourceforge.plantuml.utils.Position.[]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test688");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        java.util.Collection<java.lang.String> strCollection5 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        java.util.Collection<java.lang.String> strCollection6 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(strCollection5);
        org.junit.Assert.assertNull(strCollection6);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test689");
        net.sourceforge.plantuml.tim.builtin.LogicalNot logicalNot0 = new net.sourceforge.plantuml.tim.builtin.LogicalNot();
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test690");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        boolean boolean6 = tValue5.toBoolean();
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign7 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory9 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated10 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue12);
        boolean boolean17 = tValue16.toBoolean();
        boolean boolean18 = tValue16.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray32 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue16, tValue31 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList33 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, tValueArray32);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap35 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = leftAlign7.executeReturnFunction(tContext8, tMemory9, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, strMap35);
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = tValue5.notEquals(tValue36);
        boolean boolean38 = tValue5.isNumber();
        net.sourceforge.plantuml.json.JsonValue jsonValue39 = tValue5.toJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue41 = tValue5.equalsOperation(tValue40);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TValue.toString()\" because \"v2\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(tValue16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(tValueArray32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(jsonValue39);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test691");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam10 = null;
        net.sourceforge.plantuml.ebnf.ETileZeroOrMore eTileZeroOrMore11 = new net.sourceforge.plantuml.ebnf.ETileZeroOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam10);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic12 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileZeroOrMore11.drawU(uGraphic12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test692");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        java.lang.String str3 = eaterTheme2.getName();
        net.sourceforge.plantuml.nio.PathSystem pathSystem4 = eaterTheme2.getNewImportedFiles();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pathSystem4);
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test693");
        net.sourceforge.plantuml.ebnf.ETileEmpty eTileEmpty0 = new net.sourceforge.plantuml.ebnf.ETileEmpty();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileEmpty0.getH1(stringBounder1);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder3 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.geom.MinMax minMax4 = eTileEmpty0.getMinMax(stringBounder3);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: class net.sourceforge.plantuml.ebnf.ETileEmpty");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test694");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.tim.EaterLegacyDefineLong eaterLegacyDefineLong5 = new net.sourceforge.plantuml.tim.EaterLegacyDefineLong(stringLocated4);
        net.sourceforge.plantuml.tim.TContext tContext6 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal7 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie8 = tMemoryGlobal7.variablesNames3();
        tMemoryGlobal7.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf12 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        tMemoryGlobal7.addIf(executionContextIf12);
        tMemoryGlobal7.dumpDebug("rr5nEOYOVfCnc0DZua69pW00");
        // The following exception was thrown during execution in test generation
        try {
            eaterLegacyDefineLong5.analyze(tContext6, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.tim.EaterException; message: a001");
        } catch (net.sourceforge.plantuml.tim.EaterException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
        org.junit.Assert.assertNotNull(trie8);
        org.junit.Assert.assertNotNull(executionContextIf12);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test695");
        double[] doubleArray0 = new double[] {};
        net.sourceforge.plantuml.json.JsonArray jsonArray1 = net.sourceforge.plantuml.json.Json.array(doubleArray0);
        net.sourceforge.plantuml.json.JsonArray jsonArray3 = jsonArray1.add((float) 'K');
        net.sourceforge.plantuml.json.JsonArray jsonArray5 = jsonArray3.add((double) (byte) -1);
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertNotNull(jsonArray1);
        org.junit.Assert.assertNotNull(jsonArray3);
        org.junit.Assert.assertNotNull(jsonArray5);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test696");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) iSkinParam13);
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test697");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        java.lang.Object obj5 = null;
        boolean boolean6 = jsonObject3.equals(obj5);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonObject3.cloneMe();
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject3.remove("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonObject9);
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test698");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray6 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        char[] charArray7 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2);
        net.sourceforge.plantuml.code.ByteArray byteArray8 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'Z', 'P', '8', '=' });
        org.junit.Assert.assertNotNull(byteArray8);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test699");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie1 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach2 = tMemoryGlobal0.pollForeach();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal0.variablesNames3();
        org.junit.Assert.assertNotNull(trie1);
        org.junit.Assert.assertNull(executionContextForeach2);
        org.junit.Assert.assertNotNull(trie3);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test700");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.trimSmart((int) '#');
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines4.removeStartingAndEnding("ARG:2cGA", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [0, -44) out of bounds for length 8");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(blocLines4);
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test701");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = lineLocationImpl2.oneLineRead();
        int int4 = lineLocationImpl3.getPosition();
        net.sourceforge.plantuml.utils.LineLocation lineLocation5 = lineLocationImpl3.getParent();
        org.junit.Assert.assertNotNull(lineLocationImpl3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNull(lineLocation5);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test702");
        net.sourceforge.plantuml.tim.builtin.JsonKeyExists jsonKeyExists0 = new net.sourceforge.plantuml.tim.builtin.JsonKeyExists();
        net.sourceforge.plantuml.tim.builtin.JsonRemove jsonRemove2 = new net.sourceforge.plantuml.tim.builtin.JsonRemove();
        java.lang.String[] strArray16 = new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" };
        java.util.LinkedHashSet<java.lang.String> strSet17 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean18 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet17, strArray16);
        boolean boolean19 = jsonRemove2.canCover((int) (short) 10, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean20 = jsonKeyExists0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet17);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test703");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        net.sourceforge.plantuml.tim.expression.Token token6 = new net.sourceforge.plantuml.tim.expression.Token('#', tokenType1, jsonValue3);
        java.lang.String str7 = token6.toString();
        java.lang.String str8 = token6.getSurface();
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "OPEN_PAREN_MATH{#}" + "'", str7, "OPEN_PAREN_MATH{#}");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "#" + "'", str8, "#");
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test704");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIncludeDef eaterIncludeDef1 = new net.sourceforge.plantuml.tim.EaterIncludeDef(stringLocated0);
        java.lang.String str2 = eaterIncludeDef1.getLocation();
        java.lang.String str3 = eaterIncludeDef1.getLocation();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue5 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext6 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal7 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean8 = tMemoryGlobal7.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue11 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = jsonValue11.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue11);
        boolean boolean14 = jsonValue11.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue15 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue11);
        boolean boolean16 = tValue15.toBoolean();
        boolean boolean17 = tValue15.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue19 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = jsonValue19.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue19);
        boolean boolean22 = jsonValue19.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue23 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue19);
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = jsonValue25.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue25);
        boolean boolean28 = jsonValue25.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue29 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue25);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = jsonValue31.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue31);
        boolean boolean34 = jsonValue31.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue35 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue31);
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = tValue29.dividedBy(tValue35);
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue39 = jsonValue38.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue38);
        boolean boolean41 = jsonValue38.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue38);
        boolean boolean43 = tValue42.toBoolean();
        boolean boolean44 = tValue42.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = tValue35.equalsOperation(tValue42);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign46 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext47 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory48 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated49 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = jsonValue51.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue51);
        boolean boolean54 = jsonValue51.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue51);
        boolean boolean56 = tValue55.toBoolean();
        boolean boolean57 = tValue55.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = jsonValue59.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue59);
        boolean boolean62 = jsonValue59.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue63 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue59);
        net.sourceforge.plantuml.json.JsonValue jsonValue65 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue66 = jsonValue65.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue65);
        boolean boolean68 = jsonValue65.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue65);
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = tValue63.dividedBy(tValue69);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray71 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue55, tValue70 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList72 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean73 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList72, tValueArray71);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap74 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = leftAlign46.executeReturnFunction(tContext47, tMemory48, stringLocated49, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList72, strMap74);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.json.JsonValue jsonValue83 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue84 = jsonValue83.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue83);
        boolean boolean86 = jsonValue83.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue83);
        net.sourceforge.plantuml.tim.expression.TValue tValue88 = tValue81.dividedBy(tValue87);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray89 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue15, tValue23, tValue35, tValue75, tValue88 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList90 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean91 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList90, tValueArray89);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = setVariableValue5.executeReturnFunction(tContext6, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7, stringLocated9, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList90, strMap92);
        // The following exception was thrown during execution in test generation
        try {
            eaterIncludeDef1.analyze(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(jsonValue11);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(tValue15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(jsonValue19);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(tValue23);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(tValue29);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(tValue35);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(jsonValue38);
        org.junit.Assert.assertNotNull(jsonValue39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(tValue42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(tValue55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(tValue63);
        org.junit.Assert.assertNotNull(jsonValue65);
        org.junit.Assert.assertNotNull(jsonValue66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(tValueArray71);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(jsonValue83);
        org.junit.Assert.assertNotNull(jsonValue84);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue88);
        org.junit.Assert.assertNotNull(tValueArray89);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + true + "'", boolean91 == true);
        org.junit.Assert.assertNotNull(tValue93);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test705");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.LESS_THAN_OR_EQUALS;
        int int1 = tokenOperator0.getPrecedence();
        java.lang.String str2 = tokenOperator0.getDisplay();
        org.junit.Assert.assertNotNull(tokenOperator0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 94 + "'", int1 == 94);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "<=" + "'", str2, "<=");
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test706");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileNot7.getH1(stringBounder8);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder10 = null;
        double double11 = eTileNot7.getH2(stringBounder10);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration13 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam14 = null;
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore15 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileNot7, "PFy", fontConfiguration13, iSkinParam14);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertTrue("'" + double11 + "' != '" + 0.0d + "'", double11 == 0.0d);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test707");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment2 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator0, stringLocatedList1);
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal4.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet6 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray7 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList8 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList8, stringLocatedArray7);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure10 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment2, tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, functionsSet6, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList8);
        net.sourceforge.plantuml.tim.builtin.Size size11 = new net.sourceforge.plantuml.tim.builtin.Size();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction13 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower15 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray18 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet19 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean20 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet19, strArray18);
        boolean boolean21 = lower15.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet19);
        boolean boolean22 = stringFunction13.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet19);
        boolean boolean23 = size11.canCover((int) 'K', (java.util.Set<java.lang.String>) strSet19);
        net.sourceforge.plantuml.tim.TContext tContext24 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal25 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie26 = tMemoryGlobal25.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated27 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline28 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext29 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal30 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean31 = tMemoryGlobal30.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated32 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign33 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext34 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory35 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated36 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue39 = jsonValue38.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue38);
        boolean boolean41 = jsonValue38.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue38);
        boolean boolean43 = tValue42.toBoolean();
        boolean boolean44 = tValue42.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = jsonValue46.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue46);
        boolean boolean49 = jsonValue46.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue46);
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = jsonValue52.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue52);
        boolean boolean55 = jsonValue52.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue56 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue52);
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = tValue50.dividedBy(tValue56);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray58 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue42, tValue57 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList59 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean60 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList59, tValueArray58);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap61 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = leftAlign33.executeReturnFunction(tContext34, tMemory35, stringLocated36, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList59, strMap61);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap63 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = breakline28.executeReturnFunction(tContext29, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal30, stringLocated32, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList59, strMap63);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap65 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue66 = size11.executeReturnFunction(tContext24, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal25, stringLocated27, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList59, strMap65);
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf68 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(true);
        executionContextIf68.nowInSomeElseIf();
        tMemoryGlobal25.addIf(executionContextIf68);
        tMemoryGlobal4.addIf(executionContextIf68);
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(stringLocatedArray7);
        org.junit.Assert.assertArrayEquals(stringLocatedArray7, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(trie26);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(jsonValue38);
        org.junit.Assert.assertNotNull(jsonValue39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(tValue42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(tValue56);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertNotNull(tValueArray58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValue66);
        org.junit.Assert.assertNotNull(executionContextIf68);
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test708");
        java.lang.Exception exception0 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException1 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception0);
        java.lang.Exception exception2 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException3 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception2);
        noPlantumlCompressionException1.addSuppressed((java.lang.Throwable) noPlantumlCompressionException3);
        java.lang.Exception exception5 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException6 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception5);
        java.lang.Exception exception7 = null;
        net.sourceforge.plantuml.code.NoPlantumlCompressionException noPlantumlCompressionException8 = new net.sourceforge.plantuml.code.NoPlantumlCompressionException(exception7);
        noPlantumlCompressionException6.addSuppressed((java.lang.Throwable) noPlantumlCompressionException8);
        noPlantumlCompressionException3.addSuppressed((java.lang.Throwable) noPlantumlCompressionException6);
        net.sourceforge.plantuml.utils.BlocLines blocLines13 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines15 = blocLines13.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated16 = blocLines15.getFirst();
        net.sourceforge.plantuml.tim.EaterException eaterException17 = new net.sourceforge.plantuml.tim.EaterException("Adding an EBNF documentation comment with 1 lines of text", stringLocated16);
        noPlantumlCompressionException6.addSuppressed((java.lang.Throwable) eaterException17);
        org.junit.Assert.assertNotNull(blocLines13);
        org.junit.Assert.assertNotNull(blocLines15);
        org.junit.Assert.assertNotNull(stringLocated16);
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test709");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration4 = null;
        net.sourceforge.plantuml.style.Style style5 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet6 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut8 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration4, style5, hColorSet6, iSkinParam7);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double10 = eTileRegexGroupAllBut8.getWidth(stringBounder9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.fc\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test710");
        net.sourceforge.plantuml.tim.builtin.GetAllStdlib getAllStdlib0 = new net.sourceforge.plantuml.tim.builtin.GetAllStdlib();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach4 = null;
        tMemoryGlobal2.addForeach(executionContextForeach4);
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = blocLines7.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated10 = blocLines9.getFirst();
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf11 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated10);
        net.sourceforge.plantuml.tim.builtin.Backslash backslash12 = new net.sourceforge.plantuml.tim.builtin.Backslash();
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator14 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList15 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment16 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator14, stringLocatedList15);
        net.sourceforge.plantuml.tim.TContext tContext17 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal18 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie19 = tMemoryGlobal18.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet20 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray21 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList22 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean23 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList22, stringLocatedArray21);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure24 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment16, tContext17, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal18, functionsSet20, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList22);
        net.sourceforge.plantuml.utils.BlocLines blocLines26 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines28 = blocLines26.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated29 = blocLines28.getFirst();
        net.sourceforge.plantuml.tim.builtin.IntVal intVal30 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext31 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory32 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated33 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature34 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext35 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal36 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean37 = tMemoryGlobal36.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie38 = tMemoryGlobal36.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack39 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition40 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile41 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack39, codePosition40);
        tMemoryGlobal36.addWhile(executionContextWhile41);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach43 = tMemoryGlobal36.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated44 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline45 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext46 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal47 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean48 = tMemoryGlobal47.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated49 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign50 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext51 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory52 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated53 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue55 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue56 = jsonValue55.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue55);
        boolean boolean58 = jsonValue55.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue59 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue55);
        boolean boolean60 = tValue59.toBoolean();
        boolean boolean61 = tValue59.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        net.sourceforge.plantuml.json.JsonValue jsonValue69 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue70 = jsonValue69.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue69);
        boolean boolean72 = jsonValue69.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue69);
        net.sourceforge.plantuml.tim.expression.TValue tValue74 = tValue67.dividedBy(tValue73);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray75 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue59, tValue74 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList76 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean77 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, tValueArray75);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap78 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue79 = leftAlign50.executeReturnFunction(tContext51, tMemory52, stringLocated53, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap78);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap80 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = breakline45.executeReturnFunction(tContext46, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal47, stringLocated49, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap80);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap82 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = feature34.executeReturnFunction(tContext35, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal36, stringLocated44, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap82);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap84 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue85 = intVal30.executeReturnFunction(tContext31, tMemory32, stringLocated33, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap84);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = backslash12.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal18, stringLocated29, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        // The following exception was thrown during execution in test generation
{ // flaky ('try' without 'catch', 'finally' or resource declarations):         try {
            net.sourceforge.plantuml.tim.expression.TValue tValue89 = null; // flaky "4) test710(net.sourceforge.plantuml.randoop.RegressionTest1)": getAllStdlib0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap88);
// flaky "1) test710(net.sourceforge.plantuml.randoop.RegressionTest1)":             org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.tim.EaterException; message: Error on get_all_stdlib: Too many arguments");
// flaky (is never thrown in body of corresponding try statement):         } catch (net.sourceforge.plantuml.tim.EaterException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(stringLocated10);
        org.junit.Assert.assertNotNull(trie19);
        org.junit.Assert.assertNotNull(stringLocatedArray21);
        org.junit.Assert.assertArrayEquals(stringLocatedArray21, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(blocLines26);
        org.junit.Assert.assertNotNull(blocLines28);
        org.junit.Assert.assertNotNull(stringLocated29);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(trie38);
        org.junit.Assert.assertNotNull(executionContextWhile41);
        org.junit.Assert.assertNull(executionContextForeach43);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(jsonValue55);
        org.junit.Assert.assertNotNull(jsonValue56);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(tValue59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertNotNull(jsonValue69);
        org.junit.Assert.assertNotNull(jsonValue70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(tValue74);
        org.junit.Assert.assertNotNull(tValueArray75);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertNotNull(tValue79);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(tValue85);
        org.junit.Assert.assertNotNull(tValue87);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test711");
        net.sourceforge.plantuml.tim.builtin.Backslash backslash0 = new net.sourceforge.plantuml.tim.builtin.Backslash();
        net.sourceforge.plantuml.tim.builtin.Substr substr2 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent4 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib6 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower8 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet12 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet12, strArray11);
        boolean boolean14 = lower8.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean15 = getStdlib6.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean16 = percent4.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet12);
        boolean boolean17 = substr2.canCover(0, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean18 = backslash0.canCover((int) (byte) 100, (java.util.Set<java.lang.String>) strSet12);
        net.sourceforge.plantuml.tim.builtin.Size size20 = new net.sourceforge.plantuml.tim.builtin.Size();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction22 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower24 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray27 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet28 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean29 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet28, strArray27);
        boolean boolean30 = lower24.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet28);
        boolean boolean31 = stringFunction22.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet28);
        boolean boolean32 = size20.canCover((int) 'K', (java.util.Set<java.lang.String>) strSet28);
        boolean boolean33 = backslash0.canCover(96, (java.util.Set<java.lang.String>) strSet28);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(strArray27);
        org.junit.Assert.assertArrayEquals(strArray27, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test712");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isEndDirective("SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test713");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        boolean boolean5 = jsonValue1.isString();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test714");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double9 = eTileLookAheadOrBehind5.getWidth(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test715");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        java.lang.String str4 = blocLines1.toString();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[(SL) hi!]" + "'", str4, "[(SL) hi!]");
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test716");
        net.sourceforge.plantuml.tim.builtin.LogicalAnd logicalAnd0 = new net.sourceforge.plantuml.tim.builtin.LogicalAnd();
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test717");
        net.sourceforge.plantuml.tim.builtin.IsDark isDark0 = new net.sourceforge.plantuml.tim.builtin.IsDark();
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test718");
        net.sourceforge.plantuml.preproc.Defines defines0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.builtin.Filedate filedate1 = new net.sourceforge.plantuml.tim.builtin.Filedate(defines0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.Defines.getEnvironmentValue(String)\" because \"defines\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test719");
        net.sourceforge.plantuml.code.TranscoderSmartProtected transcoderSmartProtected0 = new net.sourceforge.plantuml.code.TranscoderSmartProtected();
        java.lang.String str2 = transcoderSmartProtected0.decode("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str4 = transcoderSmartProtected0.decode("\u9eff");
        java.lang.String str6 = transcoderSmartProtected0.encode("OPEN_PAREN_MATH{#}");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "ymzmzOiFS0m2ahwE8HxLohK0" + "'", str6, "ymzmzOiFS0m2ahwE8HxLohK0");
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test720");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        boolean boolean4 = jsonValue2.isNull();
        boolean boolean5 = jsonValue2.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach7 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue2, codePosition6);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = executionContextForeach7.getJsonValue();
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = executionContextForeach7.getJsonValue();
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = executionContextForeach7.getJsonValue();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(executionContextForeach7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertNotNull(jsonValue10);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test721");
        net.sourceforge.plantuml.utils.StringTrie<double[]> doubleArrayStringTrie0 = new net.sourceforge.plantuml.utils.StringTrie<double[]>();
        double[] doubleArray2 = new double[] {};
        net.sourceforge.plantuml.json.JsonArray jsonArray3 = net.sourceforge.plantuml.json.Json.array(doubleArray2);
        doubleArrayStringTrie0.put("[]", doubleArray2);
        net.sourceforge.plantuml.utils.StringTrie<double[]> doubleArrayStringTrie6 = new net.sourceforge.plantuml.utils.StringTrie<double[]>();
        double[] doubleArray8 = new double[] {};
        net.sourceforge.plantuml.json.JsonArray jsonArray9 = net.sourceforge.plantuml.json.Json.array(doubleArray8);
        doubleArrayStringTrie6.put("[]", doubleArray8);
        double[] doubleArray12 = doubleArrayStringTrie6.get("[]");
        doubleArrayStringTrie0.put("_2QA", doubleArray12);
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] {}, 1.0E-15);
        org.junit.Assert.assertNotNull(jsonArray3);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertNotNull(jsonArray9);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new double[] {}, 1.0E-15);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test722");
        net.sourceforge.plantuml.tim.builtin.LogicalNxor logicalNxor0 = new net.sourceforge.plantuml.tim.builtin.LogicalNxor();
        net.sourceforge.plantuml.tim.builtin.Lower lower2 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray5 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet6 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet6, strArray5);
        boolean boolean8 = lower2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet6);
        net.sourceforge.plantuml.tim.builtin.Upper upper10 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray14 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet15 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet15, strArray14);
        boolean boolean17 = upper10.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet15);
        boolean boolean18 = lower2.canCover(100, (java.util.Set<java.lang.String>) strSet15);
        boolean boolean19 = logicalNxor0.canCover((int) '4', (java.util.Set<java.lang.String>) strSet15);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign21 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext22 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory23 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated24 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        boolean boolean31 = tValue30.toBoolean();
        boolean boolean32 = tValue30.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = jsonValue34.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue34);
        boolean boolean37 = jsonValue34.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue34);
        net.sourceforge.plantuml.json.JsonValue jsonValue40 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = jsonValue40.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue40);
        boolean boolean43 = jsonValue40.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue40);
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = tValue38.dividedBy(tValue44);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray46 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue30, tValue45 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList47 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean48 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList47, tValueArray46);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap49 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = leftAlign21.executeReturnFunction(tContext22, tMemory23, stringLocated24, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList47, strMap49);
        net.sourceforge.plantuml.tim.builtin.AlwaysFalse alwaysFalse52 = new net.sourceforge.plantuml.tim.builtin.AlwaysFalse();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib54 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower56 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray59 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet60 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean61 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet60, strArray59);
        boolean boolean62 = lower56.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet60);
        boolean boolean63 = getStdlib54.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet60);
        boolean boolean64 = alwaysFalse52.canCover((int) (byte) 100, (java.util.Set<java.lang.String>) strSet60);
        boolean boolean65 = leftAlign21.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet60);
        boolean boolean66 = logicalNxor0.canCover((-1), (java.util.Set<java.lang.String>) strSet60);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(jsonValue40);
        org.junit.Assert.assertNotNull(jsonValue41);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(tValueArray46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertNotNull(strArray59);
        org.junit.Assert.assertArrayEquals(strArray59, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test723");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.expandsNewline(false);
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.removeEmptyLines();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test724");
        double double3 = net.sourceforge.plantuml.utils.MathUtils.max(10.0d, (double) 0L, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test725");
        net.sourceforge.plantuml.tim.TFunctionSignature tFunctionSignature2 = new net.sourceforge.plantuml.tim.TFunctionSignature("PFy0", (int) (byte) 1);
        int int3 = tFunctionSignature2.getNbArg();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test726");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        boolean boolean2 = eaterElseIf1.isTrue();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = eaterElseIf1.eatAndGetSpaces();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test727");
        net.sourceforge.plantuml.ebnf.ETileEmpty eTileEmpty0 = new net.sourceforge.plantuml.ebnf.ETileEmpty();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileEmpty0.getH2(stringBounder1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind7 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind((net.sourceforge.plantuml.ebnf.ETile) eTileEmpty0, fontConfiguration3, style4, hColorSet5, "PFy0\n");
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileEmpty0.getH1(stringBounder8);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam10 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional11 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileEmpty0, iSkinParam10);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test728");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        net.sourceforge.plantuml.json.JsonArray jsonArray15 = jsonArray7.add(94);
        net.sourceforge.plantuml.json.JsonArray jsonArray17 = jsonArray7.add((float) 0);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(jsonArray15);
        org.junit.Assert.assertNotNull(jsonArray17);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test729");
        net.sourceforge.plantuml.ebnf.Zigzag zigzag3 = new net.sourceforge.plantuml.ebnf.Zigzag(0.0d, (double) (short) -1, (double) 100L);
        net.sourceforge.plantuml.klimt.UPath uPath4 = zigzag3.pathUp();
        net.sourceforge.plantuml.klimt.UPath uPath5 = zigzag3.pathDown();
        org.junit.Assert.assertNotNull(uPath4);
        org.junit.Assert.assertNotNull(uPath5);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test730");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation8 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam9 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional10 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8, iSkinParam9);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration11 = null;
        net.sourceforge.plantuml.style.Style style12 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet13 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam14 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot15 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8, fontConfiguration11, style12, hColorSet13, iSkinParam14);
        eTileConcatenation0.pushLast((net.sourceforge.plantuml.ebnf.ETile) eTileNot15);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder17 = null;
        double double18 = eTileNot15.getH1(stringBounder17);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder19 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double20 = eTileNot15.getWidth(stringBounder19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.font\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test731");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) '#');
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test732");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        boolean boolean6 = tValue5.toBoolean();
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign7 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory9 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated10 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue12);
        boolean boolean17 = tValue16.toBoolean();
        boolean boolean18 = tValue16.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray32 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue16, tValue31 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList33 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, tValueArray32);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap35 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = leftAlign7.executeReturnFunction(tContext8, tMemory9, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, strMap35);
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = tValue5.notEquals(tValue36);
        net.sourceforge.plantuml.tim.expression.Token token38 = tValue5.toToken();
        net.sourceforge.plantuml.json.JsonValue jsonValue40 = net.sourceforge.plantuml.json.JsonValue.valueOf(false);
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = new net.sourceforge.plantuml.tim.expression.TValue(jsonValue40);
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = tValue5.notEquals(tValue41);
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(tValue16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(tValueArray32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertNotNull(token38);
        org.junit.Assert.assertNotNull(jsonValue40);
        org.junit.Assert.assertNotNull(tValue42);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test733");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        java.util.Collection<java.lang.String> strCollection5 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        java.util.Collection<java.lang.String> strCollection6 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        net.sourceforge.plantuml.command.ParserPass parserPass7 = null;
        boolean boolean8 = uBrexCommandEbnfMultilines0.isEligibleFor(parserPass7);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(strCollection5);
        org.junit.Assert.assertNull(strCollection6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test734");
        byte[] byteArray1 = net.sourceforge.plantuml.code.Upf9Encoder.encodeChar('#');
        java.lang.String str2 = net.sourceforge.plantuml.utils.Base64Coder.encodeLines(byteArray1);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 35 });
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "Iw==\n" + "'", str2, "Iw==\n");
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test735");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.expression.TokenIterator tokenIterator1 = tokenStack0.tokenIterator();
        net.sourceforge.plantuml.tim.expression.Knowledge knowledge2 = null;
        net.sourceforge.plantuml.tim.StringEater stringEater4 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated5 = stringEater4.getStringLocated();
        net.sourceforge.plantuml.tim.EaterIf eaterIf6 = new net.sourceforge.plantuml.tim.EaterIf(stringLocated5);
        net.sourceforge.plantuml.tim.expression.ShuntingYard shuntingYard7 = new net.sourceforge.plantuml.tim.expression.ShuntingYard(tokenIterator1, knowledge2, stringLocated5);
        org.junit.Assert.assertNotNull(tokenIterator1);
        org.junit.Assert.assertNotNull(stringLocated5);
    }

    @Test
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test736");
        net.sourceforge.plantuml.tim.TFunctionSignature tFunctionSignature2 = new net.sourceforge.plantuml.tim.TFunctionSignature("<=", 10);
    }

    @Test
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test737");
        java.util.Set<java.lang.String> strSet2 = null;
        net.sourceforge.plantuml.tim.TFunctionSignature tFunctionSignature3 = new net.sourceforge.plantuml.tim.TFunctionSignature("85e9d13c615f3114b3e467a327c15cf6", (int) '4', strSet2);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test738");
        net.sourceforge.plantuml.tim.builtin.Size size0 = new net.sourceforge.plantuml.tim.builtin.Size();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction2 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = stringFunction2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = size0.canCover((int) 'K', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie15 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated16 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline17 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext18 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal19 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean20 = tMemoryGlobal19.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign22 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext23 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory24 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated25 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = jsonValue27.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue27);
        boolean boolean30 = jsonValue27.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue27);
        boolean boolean32 = tValue31.toBoolean();
        boolean boolean33 = tValue31.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = jsonValue35.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue35);
        boolean boolean38 = jsonValue35.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue35);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue42 = jsonValue41.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue41);
        boolean boolean44 = jsonValue41.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue41);
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = tValue39.dividedBy(tValue45);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray47 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue31, tValue46 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList48 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean49 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, tValueArray47);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap50 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue51 = leftAlign22.executeReturnFunction(tContext23, tMemory24, stringLocated25, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap50);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap52 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue53 = breakline17.executeReturnFunction(tContext18, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal19, stringLocated21, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap52);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap54 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = size0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated16, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap54);
        net.sourceforge.plantuml.json.JsonValue jsonValue57 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = jsonValue57.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue57);
        boolean boolean60 = jsonValue57.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue57);
        boolean boolean62 = tValue61.toBoolean();
        boolean boolean63 = tValue61.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = tValue55.greaterThanOrEquals(tValue61);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(trie15);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(jsonValue41);
        org.junit.Assert.assertNotNull(jsonValue42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(tValueArray47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(tValue51);
        org.junit.Assert.assertNotNull(tValue53);
        org.junit.Assert.assertNotNull(tValue55);
        org.junit.Assert.assertNotNull(jsonValue57);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(tValue64);
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test739");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value("hi!");
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign2 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory4 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated5 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = jsonValue7.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue7);
        boolean boolean10 = jsonValue7.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue11 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue7);
        boolean boolean12 = tValue11.toBoolean();
        boolean boolean13 = tValue11.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue16 = jsonValue15.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue15);
        boolean boolean18 = jsonValue15.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue19 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue15);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = jsonValue21.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue21);
        boolean boolean24 = jsonValue21.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue25 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue21);
        net.sourceforge.plantuml.tim.expression.TValue tValue26 = tValue19.dividedBy(tValue25);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray27 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue11, tValue26 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList28 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean29 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList28, tValueArray27);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap30 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = leftAlign2.executeReturnFunction(tContext3, tMemory4, stringLocated5, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList28, strMap30);
        boolean boolean32 = jsonValue1.equals((java.lang.Object) stringLocated5);
        boolean boolean33 = jsonValue1.isObject();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(tValue11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(tValue25);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertNotNull(tValueArray27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test740");
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet0 = new net.sourceforge.plantuml.tim.FunctionsSet();
        boolean boolean2 = functionsSet0.doesFunctionExist("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet3 = new net.sourceforge.plantuml.tim.FunctionsSet();
        boolean boolean5 = functionsSet3.doesFunctionExist("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = jsonValue9.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue9);
        boolean boolean12 = jsonValue9.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue9);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue16 = jsonValue15.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue15);
        boolean boolean18 = jsonValue15.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue19 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue15);
        net.sourceforge.plantuml.tim.expression.TValue tValue20 = tValue13.dividedBy(tValue19);
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = jsonValue22.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue22);
        boolean boolean25 = jsonValue22.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue26 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue22);
        boolean boolean27 = tValue26.toBoolean();
        boolean boolean28 = tValue26.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue29 = tValue19.equalsOperation(tValue26);
        boolean boolean30 = tValue29.toBoolean();
        int int31 = tValue29.toInt();
        net.sourceforge.plantuml.tim.expression.Token token32 = tValue29.toToken();
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument33 = new net.sourceforge.plantuml.tim.TFunctionArgument("0", tValue29);
        net.sourceforge.plantuml.tim.TFunctionArgument[] tFunctionArgumentArray34 = new net.sourceforge.plantuml.tim.TFunctionArgument[] { tFunctionArgument33 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.TFunctionArgument> tFunctionArgumentList35 = new java.util.ArrayList<net.sourceforge.plantuml.tim.TFunctionArgument>();
        boolean boolean36 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.TFunctionArgument>) tFunctionArgumentList35, tFunctionArgumentArray34);
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType38 = net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION;
        net.sourceforge.plantuml.tim.TFunctionImpl tFunctionImpl39 = new net.sourceforge.plantuml.tim.TFunctionImpl("[]", (java.util.List<net.sourceforge.plantuml.tim.TFunctionArgument>) tFunctionArgumentList35, true, tFunctionType38);
        tFunctionImpl39.setLegacyDefinition("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        functionsSet3.addFunction((net.sourceforge.plantuml.tim.TFunction) tFunctionImpl39);
        functionsSet0.addFunction((net.sourceforge.plantuml.tim.TFunction) tFunctionImpl39);
        java.util.Map<net.sourceforge.plantuml.tim.TFunctionSignature, net.sourceforge.plantuml.tim.TFunction> tFunctionSignatureMap44 = functionsSet0.functions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertNotNull(tValue20);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(tValue29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 1 + "'", int31 == 1);
        org.junit.Assert.assertNotNull(token32);
        org.junit.Assert.assertNotNull(tFunctionArgumentArray34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + tFunctionType38 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION + "'", tFunctionType38.equals(net.sourceforge.plantuml.tim.TFunctionType.RETURN_FUNCTION));
        org.junit.Assert.assertNotNull(tFunctionSignatureMap44);
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test741");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray3 = new net.sourceforge.plantuml.real.Real[] { realOrigin0 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList4 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4, realArray3);
        net.sourceforge.plantuml.real.Real real6 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.Real real7 = net.sourceforge.plantuml.real.RealUtils.min((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.RealOrigin realOrigin8 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real10 = realOrigin8.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray11 = new net.sourceforge.plantuml.real.Real[] { realOrigin8 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList12 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList12, realArray11);
        net.sourceforge.plantuml.real.Real real14 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList12);
        net.sourceforge.plantuml.real.Real real16 = real14.addFixed((double) 10L);
        real14.printCreationStackTrace();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real18 = net.sourceforge.plantuml.real.RealUtils.middle(real7, real14);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class net.sourceforge.plantuml.real.RealMin cannot be cast to class net.sourceforge.plantuml.real.RealMoveable (net.sourceforge.plantuml.real.RealMin and net.sourceforge.plantuml.real.RealMoveable are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realArray3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(real7);
        org.junit.Assert.assertNotNull(realOrigin8);
        org.junit.Assert.assertNotNull(real10);
        org.junit.Assert.assertNotNull(realArray11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(real14);
        org.junit.Assert.assertNotNull(real16);
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test742");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        java.lang.Object obj5 = null;
        boolean boolean6 = jsonObject3.equals(obj5);
        boolean boolean7 = jsonObject3.isArray();
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = jsonObject3.add("_2QA", (float) 2);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = jsonObject10.add("PFy0", (float) '#');
        boolean boolean15 = jsonObject13.contains("ZP8A");
        java.util.Spliterator<net.sourceforge.plantuml.json.JsonObject.Member> memberSpliterator16 = jsonObject13.spliterator();
        net.sourceforge.plantuml.json.JsonObject jsonObject19 = jsonObject13.set("JvY-ZGTaRUc_sEoWKlhgsCiiyKzpCJNKKGbU2u0yNO8xucHYXIUGbIZXS8eQ2sUKaMmgcIElyzW5LCWULOZa6000", false);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(jsonObject10);
        org.junit.Assert.assertNotNull(jsonObject13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(memberSpliterator16);
        org.junit.Assert.assertNotNull(jsonObject19);
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test743");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration4 = null;
        net.sourceforge.plantuml.style.Style style5 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet6 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut8 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration4, style5, hColorSet6, iSkinParam7);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double10 = eTileRegexGroupAllBut8.getH2(stringBounder9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.fc\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test744");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator2 = net.sourceforge.plantuml.tim.expression.TokenOperator.getTokenOperator(' ', '4');
        org.junit.Assert.assertNull(tokenOperator2);
    }

    @Test
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test745");
        net.sourceforge.plantuml.tim.expression.TValue tValue2 = net.sourceforge.plantuml.tim.expression.TValue.fromString("");
        int int3 = tValue2.toInt();
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument4 = new net.sourceforge.plantuml.tim.TFunctionArgument("L7-Hza4Lh7vmg3wzOH9glR2h-YRHDh9WJgqVYgm9omnRA7TPn3xJbD9u3f8Qx8TD7B4vtGL03i10Gvzf74tQxgAA", tValue2);
        org.junit.Assert.assertNotNull(tValue2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test746");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = jsonValue7.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue7);
        boolean boolean10 = jsonValue7.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue11 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue7);
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = tValue5.dividedBy(tValue11);
        net.sourceforge.plantuml.tim.expression.Token token13 = tValue5.toToken();
        net.sourceforge.plantuml.tim.expression.TokenType tokenType14 = token13.getTokenType();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(tValue11);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(token13);
        org.junit.Assert.assertTrue("'" + tokenType14 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.JSON_DATA + "'", tokenType14.equals(net.sourceforge.plantuml.tim.expression.TokenType.JSON_DATA));
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test747");
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder0 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor1 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone2 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder3 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder0, stringCompressor1, (net.sourceforge.plantuml.code.Compression) compressionNone2);
        net.sourceforge.plantuml.code.AsciiEncoderBase64 asciiEncoderBase64_4 = new net.sourceforge.plantuml.code.AsciiEncoderBase64();
        net.sourceforge.plantuml.code.CompressionNone compressionNone6 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray11 = compressionNone6.compress(byteArray10);
        byte[] byteArray12 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray11);
        java.lang.String str13 = asciiEncoderBase64_4.encode(byteArray12);
        java.lang.String str14 = net.sourceforge.plantuml.utils.SignatureUtils.toString(byteArray12);
        net.sourceforge.plantuml.code.ByteArray byteArray15 = compressionNone2.decompress(byteArray12);
        byte[] byteArray16 = null;
        byte[] byteArray17 = compressionNone2.compress(byteArray16);
        org.junit.Assert.assertNotNull(transcoder3);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA" + "'", str13, "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "JvY-ZGTaRUc_sEoWKlhgsCiiyKzpCJNKKGbU2u0yNO8xucHYXIUGbIZXS8eQ2sUKaMmgcIElyzW5LCWULOZa6000" + "'", str14, "JvY-ZGTaRUc_sEoWKlhgsCiiyKzpCJNKKGbU2u0yNO8xucHYXIUGbIZXS8eQ2sUKaMmgcIElyzW5LCWULOZa6000");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertNull(byteArray17);
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test748");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject5 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject8 = jsonObject5.add("CLOSE_PAREN_MATH{}", jsonValue7);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject8.asObject();
        boolean boolean12 = jsonObject8.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = jsonObject0.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject8);
        net.sourceforge.plantuml.json.JsonObject jsonObject16 = jsonObject8.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        net.sourceforge.plantuml.json.JsonValue jsonValue17 = jsonObject16.cloneMe();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonObject8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(jsonObject13);
        org.junit.Assert.assertNotNull(jsonObject16);
        org.junit.Assert.assertNotNull(jsonValue17);
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test749");
        net.sourceforge.plantuml.code.AsciiEncoderBase64 asciiEncoderBase64_0 = new net.sourceforge.plantuml.code.AsciiEncoderBase64();
        net.sourceforge.plantuml.code.CompressionNone compressionNone2 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray7 = compressionNone2.compress(byteArray6);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray7);
        java.lang.String str9 = asciiEncoderBase64_0.encode(byteArray8);
        byte[] byteArray11 = asciiEncoderBase64_0.decode("rr5nEOYOVfCnc0DZua69pW00");
        byte[] byteArray14 = new byte[] { (byte) -1, (byte) 100 };
        java.lang.String str15 = asciiEncoderBase64_0.encode(byteArray14);
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray21 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray18, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray22 = net.sourceforge.plantuml.code.ByteArray.from(byteArray18);
        char[] charArray23 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray18);
        java.lang.String str24 = asciiEncoderBase64_0.encode(byteArray18);
        byte[] byteArray26 = asciiEncoderBase64_0.decode("ZP8=\n");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA" + "'", str9, "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) -82, (byte) -66, (byte) 103, (byte) 16, (byte) -26, (byte) 14, (byte) 85, (byte) -16, (byte) -89, (byte) 115, (byte) 64, (byte) -39, (byte) -71, (byte) -82, (byte) -67, (byte) -91, (byte) 109, (byte) 52 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -1, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "_2QA" + "'", str15, "_2QA");
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray21);
        org.junit.Assert.assertArrayEquals(charArray21, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertNotNull(charArray23);
        org.junit.Assert.assertArrayEquals(charArray23, new char[] { 'Z', 'P', '8', '=' });
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "ZP8A" + "'", str24, "ZP8A");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test750");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterOption eaterOption1 = new net.sourceforge.plantuml.tim.EaterOption(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            char char2 = eaterOption1.eatOneChar();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.charAt(int)\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test751");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterIfndef eaterIfndef96 = new net.sourceforge.plantuml.tim.EaterIfndef(stringLocated20);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
    }

    @Test
    public void test752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test752");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration4 = null;
        net.sourceforge.plantuml.style.Style style5 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet6 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut8 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration4, style5, hColorSet6, iSkinParam7);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration9 = null;
        net.sourceforge.plantuml.style.Style style10 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet11 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam12 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut13 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration9, style10, hColorSet11, iSkinParam12);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder14 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D15 = eTileRegexGroupAllBut13.calculateDimensionSlow(stringBounder14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.fc\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
    }

    @Test
    public void test753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test753");
        net.sourceforge.plantuml.tim.builtin.Backslash backslash0 = new net.sourceforge.plantuml.tim.builtin.Backslash();
        net.sourceforge.plantuml.tim.builtin.Substr substr2 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent4 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib6 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower8 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet12 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet12, strArray11);
        boolean boolean14 = lower8.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean15 = getStdlib6.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean16 = percent4.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet12);
        boolean boolean17 = substr2.canCover(0, (java.util.Set<java.lang.String>) strSet12);
        boolean boolean18 = backslash0.canCover((int) (byte) 100, (java.util.Set<java.lang.String>) strSet12);
        net.sourceforge.plantuml.tim.builtin.Dollar dollar20 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray27 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet28 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean29 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet28, strArray27);
        boolean boolean30 = dollar20.canCover((int) '4', (java.util.Set<java.lang.String>) strSet28);
        boolean boolean31 = backslash0.canCover(0, (java.util.Set<java.lang.String>) strSet28);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(strArray27);
        org.junit.Assert.assertArrayEquals(strArray27, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test754");
        int int1 = net.sourceforge.plantuml.utils.BlocLines.nbStartingSpace((java.lang.CharSequence) "\u2052");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test755");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.expandsNewline(false);
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines5.eventuallyMoveAllEmptyBracket();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
    }

    @Test
    public void test756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test756");
        net.sourceforge.plantuml.code.PairInt pairInt2 = new net.sourceforge.plantuml.code.PairInt((int) (byte) -1, (-1));
    }

    @Test
    public void test757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test757");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.tim.EaterForeach eaterForeach5 = new net.sourceforge.plantuml.tim.EaterForeach(stringLocated4);
        boolean boolean6 = eaterForeach5.isSkip();
        java.lang.String str7 = eaterForeach5.getVarname();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test758");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double2 = eTileAlternation0.getH2(stringBounder1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test759");
        net.sourceforge.plantuml.code.deflate.OutputStreamProtected outputStreamProtected0 = new net.sourceforge.plantuml.code.deflate.OutputStreamProtected();
        byte[] byteArray1 = outputStreamProtected0.toByteArray();
        outputStreamProtected0.write(0);
        outputStreamProtected0.close();
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
    }

    @Test
    public void test760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test760");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray8.add((double) (byte) 1);
        net.sourceforge.plantuml.json.JsonArray jsonArray12 = jsonArray10.add(7);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray15 = jsonArray12.set((int) (short) -1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index -1 out of bounds for length 8");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertNotNull(jsonArray12);
    }

    @Test
    public void test761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test761");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        boolean boolean8 = token7.getLeftAssociativity();
        net.sourceforge.plantuml.tim.expression.TokenType tokenType9 = token7.getTokenType();
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + tokenType9 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType9.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
    }

    @Test
    public void test762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test762");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.expression.TokenIterator tokenIterator1 = tokenStack0.tokenIterator();
        net.sourceforge.plantuml.tim.expression.Token token2 = tokenIterator1.nextToken();
        org.junit.Assert.assertNotNull(tokenIterator1);
        org.junit.Assert.assertNull(token2);
    }

    @Test
    public void test763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test763");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        net.sourceforge.plantuml.utils.LineLocation lineLocation3 = lineLocationImpl2.getParent();
        java.lang.String str4 = lineLocationImpl2.getDescription();
        org.junit.Assert.assertNull(lineLocation3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "64ff" + "'", str4, "64ff");
    }

    @Test
    public void test764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test764");
        net.sourceforge.plantuml.code.PairInt pairInt2 = new net.sourceforge.plantuml.code.PairInt(0, (int) '0');
        net.sourceforge.plantuml.code.PairInt pairInt3 = pairInt2.rotate();
        int int4 = pairInt3.getY();
        org.junit.Assert.assertNotNull(pairInt3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test765");
        net.sourceforge.plantuml.tim.builtin.Chr chr0 = new net.sourceforge.plantuml.tim.builtin.Chr();
    }

    @Test
    public void test766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test766");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject5 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject8 = jsonObject5.add("CLOSE_PAREN_MATH{}", jsonValue7);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject8.asObject();
        boolean boolean12 = jsonObject8.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = jsonObject0.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject8);
        net.sourceforge.plantuml.json.JsonObject jsonObject16 = jsonObject8.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        boolean boolean17 = jsonObject8.isObject();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonObject8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(jsonObject13);
        org.junit.Assert.assertNotNull(jsonObject16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test767");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex1 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor2 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder3 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor4 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone5 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder6 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder3, stringCompressor4, (net.sourceforge.plantuml.code.Compression) compressionNone5);
        net.sourceforge.plantuml.code.CompressionNone compressionNone8 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray13 = compressionNone8.compress(byteArray12);
        byte[] byteArray14 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray13);
        net.sourceforge.plantuml.code.ByteArray byteArray15 = compressionNone5.decompress(byteArray13);
        net.sourceforge.plantuml.code.Transcoder transcoder16 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex1, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor2, (net.sourceforge.plantuml.code.Compression) compressionNone5);
        java.lang.String str18 = diagramSourceCompressor2.compress("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str20 = diagramSourceCompressor2.decompress("");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip21 = new net.sourceforge.plantuml.code.CompressionGZip();
        net.sourceforge.plantuml.code.Transcoder transcoder22 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex0, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor2, (net.sourceforge.plantuml.code.Compression) compressionGZip21);
        byte[] byteArray24 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw("\u9eff");
        char[] charArray27 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray24, (int) '0', 1);
        java.lang.String str28 = asciiEncoderHex0.encode(byteArray24);
        byte[] byteArray31 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray34 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray31, (int) (byte) 0, 1);
        byte[] byteArray35 = net.sourceforge.plantuml.utils.Base64Coder.decode(charArray34);
        java.lang.String str36 = asciiEncoderHex0.encode(byteArray35);
        org.junit.Assert.assertNotNull(transcoder6);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertNotNull(transcoder16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str18, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNotNull(transcoder22);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertNotNull(charArray27);
// flaky "5) test767(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertArrayEquals(charArray27, new char[] { 'f', 'Q', '=', '=' });
// flaky "2) test767(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str28 + "' != '" + "7aa78884d121601dfbd289d6c74fc19e3adf57bc19d01daef113f4700fa5bdb277246ed89361f66b56e4c1d83f811ea07d09145b21a34649a471eeeda9d92375" + "'", str28, "7aa78884d121601dfbd289d6c74fc19e3adf57bc19d01daef113f4700fa5bdb277246ed89361f66b56e4c1d83f811ea07d09145b21a34649a471eeeda9d92375");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 100 });
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "64" + "'", str36, "64");
    }

    @Test
    public void test768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test768");
        java.lang.String[] strArray20 = new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration23 = null;
        net.sourceforge.plantuml.style.Style style24 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet25 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam26 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroup eTileRegexGroup27 = new net.sourceforge.plantuml.ebnf.ETileRegexGroup((java.util.List<java.lang.String>) strList21, fontConfiguration23, style24, hColorSet25, iSkinParam26);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder28 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double29 = eTileRegexGroup27.getH2(stringBounder28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.fc\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test769");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1;
        net.sourceforge.plantuml.ebnf.Token token2 = new net.sourceforge.plantuml.ebnf.Token(symbol0, "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        net.sourceforge.plantuml.ebnf.Symbol symbol3 = token2.getSymbol();
        net.sourceforge.plantuml.ebnf.Symbol symbol4 = token2.getSymbol();
        java.lang.String str5 = token2.getData();
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1 + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1));
        org.junit.Assert.assertTrue("'" + symbol3 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1 + "'", symbol3.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1));
        org.junit.Assert.assertTrue("'" + symbol4 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1 + "'", symbol4.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINAL_STRING1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start" + "'", str5, "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
    }

    @Test
    public void test770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test770");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        net.sourceforge.plantuml.json.JsonObject jsonObject7 = jsonObject3.add("64ff", (long) (byte) -1);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject7.remove("");
        java.util.Iterator<net.sourceforge.plantuml.json.JsonObject.Member> memberItor10 = jsonObject9.iterator();
        boolean boolean11 = jsonObject9.isObject();
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(jsonObject7);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertNotNull(memberItor10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test771");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated5 = blocLines4.getFirst();
        net.sourceforge.plantuml.tim.EaterException eaterException6 = new net.sourceforge.plantuml.tim.EaterException("Adding an EBNF documentation comment with 1 lines of text", stringLocated5);
        net.sourceforge.plantuml.tim.EaterAffectation eaterAffectation7 = new net.sourceforge.plantuml.tim.EaterAffectation(stringLocated5);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(stringLocated5);
    }

    @Test
    public void test772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test772");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.TERMINATION;
        net.sourceforge.plantuml.ebnf.Token token2 = new net.sourceforge.plantuml.ebnf.Token(symbol0, "0");
        net.sourceforge.plantuml.ebnf.Symbol symbol3 = token2.getSymbol();
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINATION + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINATION));
        org.junit.Assert.assertTrue("'" + symbol3 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINATION + "'", symbol3.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINATION));
    }

    @Test
    public void test773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test773");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines2.removeEmptyLines();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines2.toSingleLineWithHiddenNewLine();
        net.sourceforge.plantuml.utils.LineLocation lineLocation6 = blocLines2.getLocation();
        int int7 = blocLines2.size();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNull(lineLocation6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
    }

    @Test
    public void test774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test774");
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl2 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation1);
        java.lang.String str3 = lineLocationImpl2.getDescription();
        net.sourceforge.plantuml.utils.LineLocation lineLocation4 = lineLocationImpl2.getParent();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "64ff" + "'", str3, "64ff");
        org.junit.Assert.assertNull(lineLocation4);
    }

    @Test
    public void test775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test775");
        net.sourceforge.plantuml.utils.Position position0 = net.sourceforge.plantuml.utils.Position.LEFT;
        net.sourceforge.plantuml.klimt.geom.Rankdir rankdir1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Position position2 = position0.withRankdir(rankdir1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + position0 + "' != '" + net.sourceforge.plantuml.utils.Position.LEFT + "'", position0.equals(net.sourceforge.plantuml.utils.Position.LEFT));
    }

    @Test
    public void test776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test776");
        net.sourceforge.plantuml.utils.Obfuscate obfuscate0 = new net.sourceforge.plantuml.utils.Obfuscate();
        java.lang.String str2 = obfuscate0.obfuscate("Iw==\n");
// flaky "6) test776(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "much==\n" + "'", str2, "much==\n");
    }

    @Test
    public void test777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test777");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach2 = null;
        tMemoryGlobal0.addForeach(executionContextForeach2);
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonValue6.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue6);
        boolean boolean9 = jsonValue6.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue10 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue6);
        boolean boolean11 = tValue10.toBoolean();
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = jsonValue13.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue13);
        boolean boolean16 = jsonValue13.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue17 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue13);
        boolean boolean18 = tValue17.toBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue19 = tValue10.notEquals(tValue17);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = jsonValue21.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue21);
        boolean boolean24 = jsonValue21.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue25 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue21);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = jsonValue27.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue27);
        boolean boolean30 = jsonValue27.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue27);
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = tValue25.dividedBy(tValue31);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = jsonValue34.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue34);
        boolean boolean37 = jsonValue34.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue34);
        boolean boolean39 = tValue38.toBoolean();
        boolean boolean40 = tValue38.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = tValue31.equalsOperation(tValue38);
        boolean boolean42 = tValue41.toBoolean();
        int int43 = tValue41.toInt();
        net.sourceforge.plantuml.tim.expression.Token token44 = tValue41.toToken();
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = jsonValue46.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue46);
        boolean boolean49 = jsonValue46.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue46);
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = jsonValue52.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue52);
        boolean boolean55 = jsonValue52.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue56 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue52);
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = tValue50.dividedBy(tValue56);
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = tValue41.greaterThanOrEquals(tValue57);
        net.sourceforge.plantuml.tim.expression.TValue tValue59 = tValue19.equalsOperation(tValue41);
        net.sourceforge.plantuml.tim.TVariableScope tVariableScope60 = net.sourceforge.plantuml.tim.TVariableScope.LOCAL;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        // The following exception was thrown during execution in test generation
        try {
            tMemoryGlobal0.putVariable("<=", tValue19, tVariableScope60, stringLocated61);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(tValue10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(tValue17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(tValue25);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 1 + "'", int43 == 1);
        org.junit.Assert.assertNotNull(token44);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(tValue56);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(tValue59);
        org.junit.Assert.assertTrue("'" + tVariableScope60 + "' != '" + net.sourceforge.plantuml.tim.TVariableScope.LOCAL + "'", tVariableScope60.equals(net.sourceforge.plantuml.tim.TVariableScope.LOCAL));
    }

    @Test
    public void test778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test778");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        java.util.List<net.sourceforge.plantuml.json.JsonValue> jsonValueList14 = jsonArray7.values();
        // The following exception was thrown during execution in test generation
        try {
            double double15 = jsonArray7.asDouble();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a number: [94,94,100,1,-1,0]");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(jsonValueList14);
    }

    @Test
    public void test779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test779");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines1 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor4 = blocLines3.iterator();
        boolean boolean5 = uBrexCommandEbnfMultilines1.isCommandForbidden(blocLines3);
        int[] intArray12 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray13 = net.sourceforge.plantuml.json.Json.array(intArray12);
        net.sourceforge.plantuml.utils.BlocLines blocLines15 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines16 = blocLines15.removeEmptyLines();
        java.util.List<java.lang.String> strList17 = blocLines16.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator18 = blocLines16.spliterator();
        boolean boolean19 = jsonArray13.equals((java.lang.Object) blocLines16);
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor20 = blocLines16.iterator();
        java.lang.String str21 = uBrexCommandEbnfMultilines1.explain(blocLines16);
        java.lang.String str22 = uBrexCommandEbnfMultilines0.explain(blocLines16);
        net.sourceforge.plantuml.utils.BlocLines blocLines24 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines25 = blocLines24.removeEmptyLines();
        java.lang.String str26 = uBrexCommandEbnfMultilines0.explain(blocLines24);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines28 = blocLines24.removeFewChars((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocatedItor4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray13);
        org.junit.Assert.assertNotNull(blocLines15);
        org.junit.Assert.assertNotNull(blocLines16);
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(stringLocatedItor20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str21, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str22, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertNotNull(blocLines24);
        org.junit.Assert.assertNotNull(blocLines25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str26, "Declaring an EBNF rule with 1 lines");
    }

    @Test
    public void test780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test780");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterInclude eaterInclude1 = new net.sourceforge.plantuml.tim.EaterInclude(stringLocated0);
        net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy preprocessorIncludeStrategy2 = eaterInclude1.getPreprocessorIncludeStrategy();
        net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy preprocessorIncludeStrategy3 = eaterInclude1.getPreprocessorIncludeStrategy();
        org.junit.Assert.assertTrue("'" + preprocessorIncludeStrategy2 + "' != '" + net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy.DEFAULT + "'", preprocessorIncludeStrategy2.equals(net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy.DEFAULT));
        org.junit.Assert.assertTrue("'" + preprocessorIncludeStrategy3 + "' != '" + net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy.DEFAULT + "'", preprocessorIncludeStrategy3.equals(net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy.DEFAULT));
    }

    @Test
    public void test781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test781");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines commandCommentMultilines0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines0.mandatoryFirstTokensFast();
        java.util.Collection<java.lang.String> strCollection2 = commandCommentMultilines0.mandatoryFirstTokensFast();
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(strCollection2);
    }

    @Test
    public void test782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test782");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.LineLocation lineLocation2 = eaterElseIf1.getLineLocation();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getLocation()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test783");
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue0 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonValue6.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue6);
        boolean boolean9 = jsonValue6.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue10 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue6);
        boolean boolean11 = tValue10.toBoolean();
        boolean boolean12 = tValue10.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        boolean boolean38 = tValue37.toBoolean();
        boolean boolean39 = tValue37.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue30.equalsOperation(tValue37);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign41 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext42 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory43 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated44 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = jsonValue46.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue46);
        boolean boolean49 = jsonValue46.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue46);
        boolean boolean51 = tValue50.toBoolean();
        boolean boolean52 = tValue50.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue55 = jsonValue54.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue54);
        boolean boolean57 = jsonValue54.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue54);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = jsonValue60.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue60);
        boolean boolean63 = jsonValue60.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue60);
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = tValue58.dividedBy(tValue64);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray66 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue50, tValue65 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList67 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean68 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, tValueArray66);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap69 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = leftAlign41.executeReturnFunction(tContext42, tMemory43, stringLocated44, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, strMap69);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue73 = jsonValue72.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue72);
        boolean boolean75 = jsonValue72.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue72);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = jsonValue78.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue78);
        boolean boolean81 = jsonValue78.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue78);
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = tValue76.dividedBy(tValue82);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray84 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue10, tValue18, tValue30, tValue70, tValue83 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList85 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean86 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, tValueArray84);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap87 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue88 = setVariableValue0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated4, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, strMap87);
        boolean boolean89 = tValue88.isString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(tValue10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertNotNull(jsonValue55);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(tValueArray66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertNotNull(jsonValue73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(tValueArray84);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertNotNull(tValue88);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + true + "'", boolean89 == true);
    }

    @Test
    public void test784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test784");
        net.sourceforge.plantuml.tim.builtin.Size size0 = new net.sourceforge.plantuml.tim.builtin.Size();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction2 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = stringFunction2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = size0.canCover((int) 'K', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie15 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated16 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline17 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext18 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal19 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean20 = tMemoryGlobal19.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign22 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext23 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory24 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated25 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = jsonValue27.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue27);
        boolean boolean30 = jsonValue27.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue27);
        boolean boolean32 = tValue31.toBoolean();
        boolean boolean33 = tValue31.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = jsonValue35.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue35);
        boolean boolean38 = jsonValue35.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue35);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue42 = jsonValue41.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue41);
        boolean boolean44 = jsonValue41.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue41);
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = tValue39.dividedBy(tValue45);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray47 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue31, tValue46 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList48 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean49 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, tValueArray47);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap50 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue51 = leftAlign22.executeReturnFunction(tContext23, tMemory24, stringLocated25, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap50);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap52 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue53 = breakline17.executeReturnFunction(tContext18, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal19, stringLocated21, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap52);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap54 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = size0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated16, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList48, strMap54);
        tMemoryGlobal14.dumpDebug("85e9d13c615f3114b3e467a327c15cf6");
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(trie15);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(jsonValue41);
        org.junit.Assert.assertNotNull(jsonValue42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(tValueArray47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(tValue51);
        org.junit.Assert.assertNotNull(tValue53);
        org.junit.Assert.assertNotNull(tValue55);
    }

    @Test
    public void test785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test785");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.EQUALS;
        int int1 = tokenOperator0.getPrecedence();
        org.junit.Assert.assertNotNull(tokenOperator0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 93 + "'", int1 == 93);
    }

    @Test
    public void test786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test786");
        int int1 = net.sourceforge.plantuml.utils.MathUtils.abs((int) 'K');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 75 + "'", int1 == 75);
    }

    @Test
    public void test787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test787");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIfdef eaterIfdef1 = new net.sourceforge.plantuml.tim.EaterIfdef(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper3 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray7 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = upper3.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf13 = tMemoryGlobal12.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated14 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign15 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext16 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory17 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        boolean boolean25 = tValue24.toBoolean();
        boolean boolean26 = tValue24.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = jsonValue28.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue28);
        boolean boolean31 = jsonValue28.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue28);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = jsonValue34.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue34);
        boolean boolean37 = jsonValue34.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue34);
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = tValue32.dividedBy(tValue38);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray40 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue24, tValue39 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList41 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean42 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, tValueArray40);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap43 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = leftAlign15.executeReturnFunction(tContext16, tMemory17, stringLocated18, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap43);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap45 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = upper3.executeReturnFunction(tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, stringLocated14, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap45);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile47 = tMemoryGlobal12.pollWhile();
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = tMemoryGlobal12.getVariable("[]");
        tMemoryGlobal12.removeVariable("\u9eff");
        net.sourceforge.plantuml.tim.Trie trie52 = tMemoryGlobal12.variablesNames3();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach53 = tMemoryGlobal12.pollForeach();
        // The following exception was thrown during execution in test generation
        try {
            eaterIfdef1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(executionContextIf13);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(tValueArray40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNull(executionContextWhile47);
        org.junit.Assert.assertNull(tValue49);
        org.junit.Assert.assertNotNull(trie52);
        org.junit.Assert.assertNull(executionContextForeach53);
    }

    @Test
    public void test788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test788");
        net.sourceforge.plantuml.tim.builtin.Breakline breakline0 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign5 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext6 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory7 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated8 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue11 = jsonValue10.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue10);
        boolean boolean13 = jsonValue10.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue14 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue10);
        boolean boolean15 = tValue14.toBoolean();
        boolean boolean16 = tValue14.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue18 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue19 = jsonValue18.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue18);
        boolean boolean21 = jsonValue18.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue22 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue18);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = jsonValue24.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue24);
        boolean boolean27 = jsonValue24.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue28 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue24);
        net.sourceforge.plantuml.tim.expression.TValue tValue29 = tValue22.dividedBy(tValue28);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray30 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue14, tValue29 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList31 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList31, tValueArray30);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap33 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = leftAlign5.executeReturnFunction(tContext6, tMemory7, stringLocated8, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList31, strMap33);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap35 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = breakline0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated4, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList31, strMap35);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap37 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.TMemory tMemory38 = tMemoryGlobal2.forkFromGlobal(strMap37);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Map.size()\" because \"m\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertNotNull(jsonValue11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(tValue14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(jsonValue18);
        org.junit.Assert.assertNotNull(jsonValue19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(tValue22);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(tValue28);
        org.junit.Assert.assertNotNull(tValue29);
        org.junit.Assert.assertNotNull(tValueArray30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(tValue36);
    }

    @Test
    public void test789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test789");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        boolean boolean2 = jsonValue1.isString();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test790");
        net.sourceforge.plantuml.tim.StringEater stringEater1 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = stringEater1.getStringLocated();
        net.sourceforge.plantuml.tim.EaterReturn eaterReturn3 = new net.sourceforge.plantuml.tim.EaterReturn(stringLocated2);
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = net.sourceforge.plantuml.utils.StartUtils.getPossibleAppend(stringLocated2);
        org.junit.Assert.assertNotNull(stringLocated2);
        org.junit.Assert.assertNull(stringLocated4);
    }

    @Test
    public void test791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test791");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray3 = new net.sourceforge.plantuml.real.Real[] { realOrigin0 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList4 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4, realArray3);
        net.sourceforge.plantuml.real.Real real6 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        real6.printCreationStackTrace();
        net.sourceforge.plantuml.real.RealOrigin realOrigin8 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real10 = realOrigin8.addAtLeast(0.0d);
        // The following exception was thrown during execution in test generation
        try {
            real6.ensureBiggerThan((net.sourceforge.plantuml.real.Real) realOrigin8);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realArray3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(realOrigin8);
        org.junit.Assert.assertNotNull(real10);
    }

    @Test
    public void test792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test792");
        net.sourceforge.plantuml.tim.builtin.AlwaysFalse alwaysFalse0 = new net.sourceforge.plantuml.tim.builtin.AlwaysFalse();
        boolean boolean1 = alwaysFalse0.isUnquoted();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test793");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.Peeker<net.sourceforge.plantuml.text.StringLocated> stringLocatedPeeker8 = net.sourceforge.plantuml.utils.PeekerUtils.peeker((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        stringLocatedPeeker8.jump();
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(stringLocatedPeeker8);
    }

    @Test
    public void test794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test794");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment2 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator0, stringLocatedList1);
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal4.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet6 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray7 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList8 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList8, stringLocatedArray7);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure10 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment2, tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, functionsSet6, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList8);
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie13 = tMemoryGlobal12.variablesNames3();
        tMemoryGlobal12.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf16 = tMemoryGlobal12.peekIf();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet17 = new net.sourceforge.plantuml.tim.FunctionsSet();
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator18 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList19 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment20 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator18, stringLocatedList19);
        net.sourceforge.plantuml.tim.TContext tContext21 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal22 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie23 = tMemoryGlobal22.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet24 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray25 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList26 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList26, stringLocatedArray25);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure28 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment20, tContext21, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal22, functionsSet24, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList26);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction codeIteratorReturnFunction29 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment2, tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, functionsSet17, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList26);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated30 = codeIteratorShortComment2.peek();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.peek()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(stringLocatedArray7);
        org.junit.Assert.assertArrayEquals(stringLocatedArray7, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(trie13);
        org.junit.Assert.assertNull(executionContextIf16);
        org.junit.Assert.assertNotNull(trie23);
        org.junit.Assert.assertNotNull(stringLocatedArray25);
        org.junit.Assert.assertArrayEquals(stringLocatedArray25, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test795");
        net.sourceforge.plantuml.tim.builtin.Hex2dec hex2dec0 = new net.sourceforge.plantuml.tim.builtin.Hex2dec();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper2 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray6 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet7 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet7, strArray6);
        boolean boolean9 = upper2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet7);
        net.sourceforge.plantuml.tim.TContext tContext10 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal11 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf12 = tMemoryGlobal11.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated13 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign14 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext15 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory16 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated17 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue19 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = jsonValue19.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue19);
        boolean boolean22 = jsonValue19.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue23 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue19);
        boolean boolean24 = tValue23.toBoolean();
        boolean boolean25 = tValue23.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = jsonValue27.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue27);
        boolean boolean30 = jsonValue27.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue27);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = tValue31.dividedBy(tValue37);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray39 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue23, tValue38 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList40 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean41 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList40, tValueArray39);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap42 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = leftAlign14.executeReturnFunction(tContext15, tMemory16, stringLocated17, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList40, strMap42);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap44 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue45 = upper2.executeReturnFunction(tContext10, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal11, stringLocated13, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList40, strMap44);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile46 = tMemoryGlobal11.pollWhile();
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = tMemoryGlobal11.getVariable("[]");
        net.sourceforge.plantuml.utils.BlocLines blocLines50 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines52 = blocLines50.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated53 = blocLines52.getFirst();
        net.sourceforge.plantuml.tim.EaterLegacyDefineLong eaterLegacyDefineLong54 = new net.sourceforge.plantuml.tim.EaterLegacyDefineLong(stringLocated53);
        net.sourceforge.plantuml.text.StringLocated stringLocated55 = eaterLegacyDefineLong54.getStringLocated();
        java.util.List<net.sourceforge.plantuml.tim.expression.TValue> tValueList56 = null;
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap57 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = hex2dec0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal11, stringLocated55, tValueList56, strMap57);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(executionContextIf12);
        org.junit.Assert.assertNotNull(jsonValue19);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(tValue23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(tValueArray39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertNotNull(tValue45);
        org.junit.Assert.assertNull(executionContextWhile46);
        org.junit.Assert.assertNull(tValue48);
        org.junit.Assert.assertNotNull(blocLines50);
        org.junit.Assert.assertNotNull(blocLines52);
        org.junit.Assert.assertNotNull(stringLocated53);
        org.junit.Assert.assertNotNull(stringLocated55);
        org.junit.Assert.assertNotNull(tValue58);
    }

    @Test
    public void test796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test796");
        net.sourceforge.plantuml.utils.Direction direction0 = net.sourceforge.plantuml.utils.Direction.DOWN;
        net.sourceforge.plantuml.utils.Direction direction1 = direction0.clockwise();
        net.sourceforge.plantuml.utils.Direction direction2 = direction0.clockwise();
        net.sourceforge.plantuml.utils.Direction direction3 = direction0.clockwise();
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + net.sourceforge.plantuml.utils.Direction.DOWN + "'", direction0.equals(net.sourceforge.plantuml.utils.Direction.DOWN));
        org.junit.Assert.assertTrue("'" + direction1 + "' != '" + net.sourceforge.plantuml.utils.Direction.LEFT + "'", direction1.equals(net.sourceforge.plantuml.utils.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + direction2 + "' != '" + net.sourceforge.plantuml.utils.Direction.LEFT + "'", direction2.equals(net.sourceforge.plantuml.utils.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + net.sourceforge.plantuml.utils.Direction.LEFT + "'", direction3.equals(net.sourceforge.plantuml.utils.Direction.LEFT));
    }

    @Test
    public void test797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test797");
        net.sourceforge.plantuml.tim.builtin.ReverseColor reverseColor0 = new net.sourceforge.plantuml.tim.builtin.ReverseColor();
        net.sourceforge.plantuml.tim.builtin.Ord ord2 = new net.sourceforge.plantuml.tim.builtin.Ord();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.builtin.Upper upper12 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray16 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet17 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean18 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet17, strArray16);
        boolean boolean19 = upper12.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean20 = lower4.canCover(100, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean21 = ord2.canCover((int) (byte) 1, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean22 = reverseColor0.canCover(2, (java.util.Set<java.lang.String>) strSet17);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test798");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) eTileConcatenation0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        double double10 = eTileConcatenation0.getH2(stringBounder9);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder11 = null;
        double double12 = eTileConcatenation0.getH2(stringBounder11);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder13 = null;
        double double14 = eTileConcatenation0.getWidth(stringBounder13);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 0.0d + "'", double10 == 0.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertTrue("'" + double14 + "' != '" + 30.0d + "'", double14 == 30.0d);
    }

    @Test
    public void test799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test799");
        net.sourceforge.plantuml.json.JsonArray jsonArray0 = new net.sourceforge.plantuml.json.JsonArray();
    }

    @Test
    public void test800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test800");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterDeclareReturnFunction eaterDeclareReturnFunction96 = new net.sourceforge.plantuml.tim.EaterDeclareReturnFunction(stringLocated20);
        net.sourceforge.plantuml.tim.EaterIncludesub eaterIncludesub97 = new net.sourceforge.plantuml.tim.EaterIncludesub(stringLocated20);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
    }

    @Test
    public void test801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test801");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileOptional6.getH2(stringBounder8);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test802");
        net.sourceforge.plantuml.tim.builtin.Substr substr0 = new net.sourceforge.plantuml.tim.builtin.Substr();
        boolean boolean1 = substr0.isUnquoted();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test803");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.tim.EaterLegacyDefineLong eaterLegacyDefineLong5 = new net.sourceforge.plantuml.tim.EaterLegacyDefineLong(stringLocated4);
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = eaterLegacyDefineLong5.getStringLocated();
        net.sourceforge.plantuml.tim.TFunctionImpl tFunctionImpl7 = eaterLegacyDefineLong5.getFunction();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
        org.junit.Assert.assertNotNull(stringLocated6);
        org.junit.Assert.assertNull(tFunctionImpl7);
    }

    @Test
    public void test804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test804");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment2 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator0, stringLocatedList1);
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal4.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet6 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray7 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList8 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList8, stringLocatedArray7);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure10 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment2, tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, functionsSet6, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList8);
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie13 = tMemoryGlobal12.variablesNames3();
        tMemoryGlobal12.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf16 = tMemoryGlobal12.peekIf();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet17 = new net.sourceforge.plantuml.tim.FunctionsSet();
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator18 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList19 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment20 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator18, stringLocatedList19);
        net.sourceforge.plantuml.tim.TContext tContext21 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal22 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie23 = tMemoryGlobal22.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet24 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray25 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList26 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList26, stringLocatedArray25);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure28 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment20, tContext21, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal22, functionsSet24, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList26);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction codeIteratorReturnFunction29 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment2, tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, functionsSet17, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList26);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.iterator.CodePosition codePosition30 = codeIteratorShortComment2.getCodePosition();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.getCodePosition()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(stringLocatedArray7);
        org.junit.Assert.assertArrayEquals(stringLocatedArray7, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(trie13);
        org.junit.Assert.assertNull(executionContextIf16);
        org.junit.Assert.assertNotNull(trie23);
        org.junit.Assert.assertNotNull(stringLocatedArray25);
        org.junit.Assert.assertArrayEquals(stringLocatedArray25, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test805");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration4 = null;
        net.sourceforge.plantuml.style.Style style5 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet6 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut8 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration4, style5, hColorSet6, iSkinParam7);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration9 = null;
        net.sourceforge.plantuml.style.Style style10 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet11 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam12 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut13 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration9, style10, hColorSet11, iSkinParam12);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration14 = null;
        net.sourceforge.plantuml.style.Style style15 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet16 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam17 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut18 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration14, style15, hColorSet16, iSkinParam17);
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
    }

    @Test
    public void test806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test806");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((float) 10);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test807");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.getWithNewlines("[(SL) hi!]");
        org.junit.Assert.assertNotNull(blocLines1);
    }

    @Test
    public void test808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test808");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        boolean boolean2 = uBrexCommandEbnfMultilines0.syntaxWithFinalBracket();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test809");
        net.sourceforge.plantuml.tim.TContext tContext0 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory1 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = null;
        net.sourceforge.plantuml.tim.VariableManager variableManager3 = new net.sourceforge.plantuml.tim.VariableManager(tContext0, tMemory1, stringLocated2);
        java.lang.StringBuilder stringBuilder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int7 = variableManager3.replaceVariables("cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e", 100, stringBuilder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.toString()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test810");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.purge("Iw==\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "Iw==\n" + "'", str1, "Iw==\n");
    }

    @Test
    public void test811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test811");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        java.util.Collection<java.lang.String> strCollection1 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines3.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.command.CommandControl commandControl6 = uBrexCommandEbnfMultilines0.isValid(blocLines3);
        net.sourceforge.plantuml.utils.CharInspector charInspector7 = blocLines3.inspector();
        char char9 = charInspector7.peek((int) (short) 10);
        org.junit.Assert.assertNull(strCollection1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertTrue("'" + commandControl6 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl6.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(charInspector7);
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '\000' + "'", char9 == '\000');
    }

    @Test
    public void test812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test812");
        net.sourceforge.plantuml.code.AsciiEncoder asciiEncoder0 = new net.sourceforge.plantuml.code.AsciiEncoder();
        byte[] byteArray2 = asciiEncoder0.decode("bhaQ4VS7PZFbhuboLOj_Om00");
        byte[] byteArray4 = asciiEncoder0.decode("0");
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -106, (byte) -71, (byte) 26, (byte) 17, (byte) -9, (byte) 7, (byte) 102, (byte) 51, (byte) -27, (byte) -81, (byte) -119, (byte) 114, (byte) 85, (byte) -117, (byte) 127, (byte) 99, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 0, (byte) 0 });
    }

    @Test
    public void test813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test813");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.ebnf.ETile eTile1 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind6 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile1, fontConfiguration2, style3, hColorSet4, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional8 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind6, iSkinParam7);
        eTileAlternation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional8);
        net.sourceforge.plantuml.ebnf.ETile eTile10 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration11 = null;
        net.sourceforge.plantuml.style.Style style12 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet13 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind15 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile10, fontConfiguration11, style12, hColorSet13, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam16 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional17 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind15, iSkinParam16);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam18 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_19 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind15, iSkinParam18);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam20 = null;
        net.sourceforge.plantuml.ebnf.ETileZeroOrMore eTileZeroOrMore21 = new net.sourceforge.plantuml.ebnf.ETileZeroOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind15, iSkinParam20);
        eTileAlternation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind15);
        eTileAlternation0.setInZeroOrMore(false);
    }

    @Test
    public void test814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test814");
        net.sourceforge.plantuml.tim.builtin.GetAllTheme getAllTheme0 = new net.sourceforge.plantuml.tim.builtin.GetAllTheme();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.tim.StringEater stringEater4 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated5 = stringEater4.getStringLocated();
        net.sourceforge.plantuml.tim.EaterUndef eaterUndef6 = new net.sourceforge.plantuml.tim.EaterUndef(stringLocated5);
        java.util.List<net.sourceforge.plantuml.tim.expression.TValue> tValueList7 = null;
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            getAllTheme0.executeProcedureInternal(tContext1, tMemory2, stringLocated5, tValueList7, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocated5);
    }

    @Test
    public void test815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test815");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray3 = new net.sourceforge.plantuml.real.Real[] { realOrigin0 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList4 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4, realArray3);
        net.sourceforge.plantuml.real.Real real6 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.Real real8 = real6.addFixed((double) 10L);
        real6.printCreationStackTrace();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real11 = real6.addAtLeast((double) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realArray3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(real8);
    }

    @Test
    public void test816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test816");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterDeclareReturnFunction eaterDeclareReturnFunction96 = new net.sourceforge.plantuml.tim.EaterDeclareReturnFunction(stringLocated20);
        boolean boolean97 = eaterDeclareReturnFunction96.getFinalFlag();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
        org.junit.Assert.assertTrue("'" + boolean97 + "' != '" + false + "'", boolean97 == false);
    }

    @Test
    public void test817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test817");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        int[] intArray11 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray12 = net.sourceforge.plantuml.json.Json.array(intArray11);
        net.sourceforge.plantuml.utils.BlocLines blocLines14 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines15 = blocLines14.removeEmptyLines();
        java.util.List<java.lang.String> strList16 = blocLines15.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator17 = blocLines15.spliterator();
        boolean boolean18 = jsonArray12.equals((java.lang.Object) blocLines15);
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor19 = blocLines15.iterator();
        java.lang.String str20 = uBrexCommandEbnfMultilines0.explain(blocLines15);
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator21 = blocLines15.spliterator();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray12);
        org.junit.Assert.assertNotNull(blocLines14);
        org.junit.Assert.assertNotNull(blocLines15);
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(stringLocatedItor19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str20, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertNotNull(stringLocatedSpliterator21);
    }

    @Test
    public void test818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test818");
        net.sourceforge.plantuml.code.AsciiEncoderBase64 asciiEncoderBase64_0 = new net.sourceforge.plantuml.code.AsciiEncoderBase64();
        net.sourceforge.plantuml.code.CompressionNone compressionNone2 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray7 = compressionNone2.compress(byteArray6);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray7);
        java.lang.String str9 = asciiEncoderBase64_0.encode(byteArray8);
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex10 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor11 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder12 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor13 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone14 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder15 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder12, stringCompressor13, (net.sourceforge.plantuml.code.Compression) compressionNone14);
        net.sourceforge.plantuml.code.CompressionNone compressionNone17 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray21 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray22 = compressionNone17.compress(byteArray21);
        byte[] byteArray23 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray22);
        net.sourceforge.plantuml.code.ByteArray byteArray24 = compressionNone14.decompress(byteArray22);
        net.sourceforge.plantuml.code.Transcoder transcoder25 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex10, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor11, (net.sourceforge.plantuml.code.Compression) compressionNone14);
        java.lang.String str27 = diagramSourceCompressor11.compress("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str29 = diagramSourceCompressor11.decompress("");
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder30 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor31 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone32 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder33 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder30, stringCompressor31, (net.sourceforge.plantuml.code.Compression) compressionNone32);
        net.sourceforge.plantuml.code.CompressionNone compressionNone35 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray39 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray40 = compressionNone35.compress(byteArray39);
        byte[] byteArray41 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray40);
        net.sourceforge.plantuml.code.ByteArray byteArray42 = compressionNone32.decompress(byteArray40);
        net.sourceforge.plantuml.code.Transcoder transcoder43 = net.sourceforge.plantuml.code.TranscoderImpl.utf8((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderBase64_0, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor11, (net.sourceforge.plantuml.code.Compression) compressionNone32);
        byte[] byteArray45 = asciiEncoderBase64_0.decode("");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA" + "'", str9, "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
        org.junit.Assert.assertNotNull(transcoder15);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertNotNull(transcoder25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str27, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNotNull(transcoder33);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertNotNull(transcoder43);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
    }

    @Test
    public void test819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test819");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.CharInspector charInspector9 = blocLines8.inspectorWithNewlines();
        // The following exception was thrown during execution in test generation
        try {
            charInspector9.jump();
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(charInspector9);
    }

    @Test
    public void test820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test820");
        net.sourceforge.plantuml.tim.TVariableScope tVariableScope0 = net.sourceforge.plantuml.tim.TVariableScope.GLOBAL;
        org.junit.Assert.assertTrue("'" + tVariableScope0 + "' != '" + net.sourceforge.plantuml.tim.TVariableScope.GLOBAL + "'", tVariableScope0.equals(net.sourceforge.plantuml.tim.TVariableScope.GLOBAL));
    }

    @Test
    public void test821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test821");
        net.sourceforge.plantuml.ebnf.CommandEBnfSingleLine commandEBnfSingleLine0 = new net.sourceforge.plantuml.ebnf.CommandEBnfSingleLine();
        net.sourceforge.plantuml.command.ParserPass parserPass1 = null;
        boolean boolean2 = commandEBnfSingleLine0.isEligibleFor(parserPass1);
        boolean boolean3 = commandEBnfSingleLine0.syntaxWithFinalBracket();
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf4 = null;
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines5 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines6 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor9 = blocLines8.iterator();
        boolean boolean10 = uBrexCommandEbnfMultilines6.isCommandForbidden(blocLines8);
        int[] intArray17 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray18 = net.sourceforge.plantuml.json.Json.array(intArray17);
        net.sourceforge.plantuml.utils.BlocLines blocLines20 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines21 = blocLines20.removeEmptyLines();
        java.util.List<java.lang.String> strList22 = blocLines21.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator23 = blocLines21.spliterator();
        boolean boolean24 = jsonArray18.equals((java.lang.Object) blocLines21);
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor25 = blocLines21.iterator();
        java.lang.String str26 = uBrexCommandEbnfMultilines6.explain(blocLines21);
        java.lang.String str27 = uBrexCommandEbnfMultilines5.explain(blocLines21);
        net.sourceforge.plantuml.command.ParserPass parserPass28 = null;
        net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult29 = commandEBnfSingleLine0.execute(pSystemEbnf4, blocLines21, parserPass28);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(stringLocatedItor9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray18);
        org.junit.Assert.assertNotNull(blocLines20);
        org.junit.Assert.assertNotNull(blocLines21);
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(stringLocatedItor25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str26, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str27, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertNotNull(commandExecutionResult29);
    }

    @Test
    public void test822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test822");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileNot7.getH1(stringBounder8);
        net.sourceforge.plantuml.klimt.color.HColor hColor10 = eTileNot7.getBackcolor();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation11 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam12 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional13 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation11, iSkinParam12);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration14 = null;
        net.sourceforge.plantuml.style.Style style15 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet16 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam17 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot18 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation11, fontConfiguration14, style15, hColorSet16, iSkinParam17);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation19 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam20 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional21 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation19, iSkinParam20);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration22 = null;
        net.sourceforge.plantuml.style.Style style23 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet24 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam25 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot26 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation19, fontConfiguration22, style23, hColorSet24, iSkinParam25);
        eTileConcatenation11.pushLast((net.sourceforge.plantuml.ebnf.ETile) eTileNot26);
        // The following exception was thrown during execution in test generation
        try {
            eTileNot7.push((net.sourceforge.plantuml.ebnf.ETile) eTileNot26);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertNull(hColor10);
    }

    @Test
    public void test823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test823");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.tim.EaterForeach eaterForeach5 = new net.sourceforge.plantuml.tim.EaterForeach(stringLocated4);
        net.sourceforge.plantuml.tim.EaterIfndef eaterIfndef6 = new net.sourceforge.plantuml.tim.EaterIfndef(stringLocated4);
        net.sourceforge.plantuml.tim.TContext tContext7 = null;
        net.sourceforge.plantuml.tim.builtin.LogicalOr logicalOr8 = new net.sourceforge.plantuml.tim.builtin.LogicalOr();
        net.sourceforge.plantuml.tim.TContext tContext9 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline10 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean13 = tMemoryGlobal12.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated14 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign15 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext16 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory17 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        boolean boolean25 = tValue24.toBoolean();
        boolean boolean26 = tValue24.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = jsonValue28.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue28);
        boolean boolean31 = jsonValue28.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue28);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = jsonValue34.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue34);
        boolean boolean37 = jsonValue34.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue34);
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = tValue32.dividedBy(tValue38);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray40 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue24, tValue39 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList41 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean42 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, tValueArray40);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap43 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = leftAlign15.executeReturnFunction(tContext16, tMemory17, stringLocated18, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap43);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap45 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = breakline10.executeReturnFunction(tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, stringLocated14, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap45);
        net.sourceforge.plantuml.text.StringLocated stringLocated47 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline48 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext49 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal50 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean51 = tMemoryGlobal50.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign53 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory55 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated56 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = jsonValue58.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue58);
        boolean boolean61 = jsonValue58.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue58);
        boolean boolean63 = tValue62.toBoolean();
        boolean boolean64 = tValue62.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue66 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue67 = jsonValue66.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue66);
        boolean boolean69 = jsonValue66.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue66);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue73 = jsonValue72.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue72);
        boolean boolean75 = jsonValue72.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue72);
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = tValue70.dividedBy(tValue76);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray78 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue62, tValue77 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList79 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean80 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList79, tValueArray78);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap81 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = leftAlign53.executeReturnFunction(tContext54, tMemory55, stringLocated56, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList79, strMap81);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap83 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue84 = breakline48.executeReturnFunction(tContext49, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal50, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList79, strMap83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap85 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue86 = logicalOr8.executeReturnFunction(tContext9, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, stringLocated47, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList79, strMap85);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile87 = tMemoryGlobal12.peekWhile();
        tMemoryGlobal12.dumpDebug("DIRECTION");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean90 = eaterIfndef6.isTrue(tContext7, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.TContext.doesFunctionExist(String)\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(tValueArray40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(jsonValue66);
        org.junit.Assert.assertNotNull(jsonValue67);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertNotNull(jsonValue73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(tValueArray78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + true + "'", boolean80 == true);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValue84);
        org.junit.Assert.assertNotNull(tValue86);
        org.junit.Assert.assertNull(executionContextWhile87);
    }

    @Test
    public void test824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test824");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        executionContextIf1.nowInElse();
        boolean boolean3 = executionContextIf1.hasBeenBurn();
        boolean boolean4 = executionContextIf1.conditionIsOkHere();
        org.junit.Assert.assertNotNull(executionContextIf1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test825");
        net.sourceforge.plantuml.ebnf.UBrexCommandComment uBrexCommandComment0 = new net.sourceforge.plantuml.ebnf.UBrexCommandComment();
        java.util.Collection<java.lang.String> strCollection1 = uBrexCommandComment0.mandatoryFirstTokensFast();
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator2 = null;
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory4 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray5 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList6 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList6, stringLocatedArray5);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf8 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator2, tContext3, tMemory4, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList6);
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList6);
        net.sourceforge.plantuml.utils.CharInspector charInspector11 = blocLines10.inspectorWithNewlines();
        net.sourceforge.plantuml.utils.BlocLines blocLines12 = blocLines10.eventuallyMoveBracket();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = uBrexCommandComment0.explain(blocLines12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(stringLocatedArray5);
        org.junit.Assert.assertArrayEquals(stringLocatedArray5, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(charInspector11);
        org.junit.Assert.assertNotNull(blocLines12);
    }

    @Test
    public void test826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test826");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation8 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam9 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional10 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8, iSkinParam9);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration11 = null;
        net.sourceforge.plantuml.style.Style style12 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet13 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam14 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot15 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8, fontConfiguration11, style12, hColorSet13, iSkinParam14);
        eTileConcatenation0.pushLast((net.sourceforge.plantuml.ebnf.ETile) eTileNot15);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder17 = null;
        double double18 = eTileNot15.getH2(stringBounder17);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic19 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileNot15.drawU(uGraphic19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test827");
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler0 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        net.sourceforge.plantuml.json.JsonObject jsonObject1 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject1.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean5 = jsonObject4.isEmpty();
        defaultHandler0.startObjectName(jsonObject4);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject4.add("\"hi!\"", 30.0d);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(jsonObject9);
    }

    @Test
    public void test828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test828");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterDumpMemory eaterDumpMemory1 = new net.sourceforge.plantuml.tim.EaterDumpMemory(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue3 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal5.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated7 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = jsonValue9.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue9);
        boolean boolean12 = jsonValue9.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue9);
        boolean boolean14 = tValue13.toBoolean();
        boolean boolean15 = tValue13.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue17 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue18 = jsonValue17.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue17);
        boolean boolean20 = jsonValue17.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue21 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue17);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = jsonValue23.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue23);
        boolean boolean26 = jsonValue23.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue27 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue23);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = jsonValue29.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue29);
        boolean boolean32 = jsonValue29.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue33 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue29);
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = tValue27.dividedBy(tValue33);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue37 = jsonValue36.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue36);
        boolean boolean39 = jsonValue36.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue36);
        boolean boolean41 = tValue40.toBoolean();
        boolean boolean42 = tValue40.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = tValue33.equalsOperation(tValue40);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign44 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext45 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory46 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated47 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue49 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue50 = jsonValue49.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue49);
        boolean boolean52 = jsonValue49.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue53 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue49);
        boolean boolean54 = tValue53.toBoolean();
        boolean boolean55 = tValue53.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue57 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = jsonValue57.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue57);
        boolean boolean60 = jsonValue57.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue57);
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        net.sourceforge.plantuml.tim.expression.TValue tValue68 = tValue61.dividedBy(tValue67);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray69 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue53, tValue68 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList70 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean71 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList70, tValueArray69);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap72 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = leftAlign44.executeReturnFunction(tContext45, tMemory46, stringLocated47, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList70, strMap72);
        net.sourceforge.plantuml.json.JsonValue jsonValue75 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue76 = jsonValue75.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue75);
        boolean boolean78 = jsonValue75.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue79 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue75);
        net.sourceforge.plantuml.json.JsonValue jsonValue81 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue82 = jsonValue81.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue81);
        boolean boolean84 = jsonValue81.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue85 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue81);
        net.sourceforge.plantuml.tim.expression.TValue tValue86 = tValue79.dividedBy(tValue85);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray87 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue13, tValue21, tValue33, tValue73, tValue86 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList88 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean89 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList88, tValueArray87);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = setVariableValue3.executeReturnFunction(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5, stringLocated7, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList88, strMap90);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach92 = null;
        tMemoryGlobal5.addForeach(executionContextForeach92);
        // The following exception was thrown during execution in test generation
        try {
            eaterDumpMemory1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(tValue13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(jsonValue17);
        org.junit.Assert.assertNotNull(jsonValue18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(tValue21);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(tValue27);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(tValue33);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertNotNull(jsonValue37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertNotNull(jsonValue49);
        org.junit.Assert.assertNotNull(jsonValue50);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(tValue53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertNotNull(jsonValue57);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertNotNull(tValue68);
        org.junit.Assert.assertNotNull(tValueArray69);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(jsonValue75);
        org.junit.Assert.assertNotNull(jsonValue76);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(tValue79);
        org.junit.Assert.assertNotNull(jsonValue81);
        org.junit.Assert.assertNotNull(jsonValue82);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertNotNull(tValue85);
        org.junit.Assert.assertNotNull(tValue86);
        org.junit.Assert.assertNotNull(tValueArray87);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + true + "'", boolean89 == true);
        org.junit.Assert.assertNotNull(tValue91);
    }

    @Test
    public void test829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test829");
        net.sourceforge.plantuml.tim.TFunctionSignature tFunctionSignature2 = new net.sourceforge.plantuml.tim.TFunctionSignature("PFy0", (int) (byte) 1);
        java.lang.String str3 = tFunctionSignature2.getFunctionName();
        java.lang.String str4 = tFunctionSignature2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "PFy0" + "'", str3, "PFy0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "PFy0/1 []" + "'", str4, "PFy0/1 []");
    }

    @Test
    public void test830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test830");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore1 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation2 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam3 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional4 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation2, iSkinParam3);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration5 = null;
        net.sourceforge.plantuml.style.Style style6 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet7 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot9 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation2, fontConfiguration5, style6, hColorSet7, iSkinParam8);
        // The following exception was thrown during execution in test generation
        try {
            eTileOneOrMore1.push((net.sourceforge.plantuml.ebnf.ETile) eTileNot9);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test831");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.ebnf.ETile eTile1 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind6 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile1, fontConfiguration2, style3, hColorSet4, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional8 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind6, iSkinParam7);
        eTileAlternation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional8);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic10 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional8.drawU(uGraphic10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test832");
        net.sourceforge.plantuml.ebnf.Symbol symbol1 = net.sourceforge.plantuml.ebnf.Symbol.GROUPING_OPEN;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.preproc.ConfigurationStore<net.sourceforge.plantuml.preproc.OptionKey> optionKeyConfigurationStore6 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.ETileBox eTileBox7 = new net.sourceforge.plantuml.ebnf.ETileBox("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", symbol1, fontConfiguration2, style3, hColorSet4, iSkinParam5, optionKeyConfigurationStore6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.ConfigurationStore.getValue(Object)\" because \"this.option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + symbol1 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.GROUPING_OPEN + "'", symbol1.equals(net.sourceforge.plantuml.ebnf.Symbol.GROUPING_OPEN));
    }

    @Test
    public void test833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test833");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isExit((java.lang.CharSequence) "ymzmzOiFS0m2ahwE8HxLohK0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test834");
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue0 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonValue6.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue6);
        boolean boolean9 = jsonValue6.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue10 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue6);
        boolean boolean11 = tValue10.toBoolean();
        boolean boolean12 = tValue10.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        boolean boolean38 = tValue37.toBoolean();
        boolean boolean39 = tValue37.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue30.equalsOperation(tValue37);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign41 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext42 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory43 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated44 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = jsonValue46.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue46);
        boolean boolean49 = jsonValue46.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue46);
        boolean boolean51 = tValue50.toBoolean();
        boolean boolean52 = tValue50.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue55 = jsonValue54.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue54);
        boolean boolean57 = jsonValue54.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue54);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = jsonValue60.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue60);
        boolean boolean63 = jsonValue60.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue60);
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = tValue58.dividedBy(tValue64);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray66 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue50, tValue65 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList67 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean68 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, tValueArray66);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap69 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = leftAlign41.executeReturnFunction(tContext42, tMemory43, stringLocated44, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList67, strMap69);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue73 = jsonValue72.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue72);
        boolean boolean75 = jsonValue72.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue72);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = jsonValue78.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue78);
        boolean boolean81 = jsonValue78.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue78);
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = tValue76.dividedBy(tValue82);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray84 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue10, tValue18, tValue30, tValue70, tValue83 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList85 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean86 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, tValueArray84);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap87 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue88 = setVariableValue0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated4, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList85, strMap87);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach89 = null;
        tMemoryGlobal2.addForeach(executionContextForeach89);
        java.util.Set<java.lang.String> strSet91 = tMemoryGlobal2.variablesNames();
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = tMemoryGlobal2.getVariable("XzJRQQ==");
        net.sourceforge.plantuml.tim.Trie trie94 = tMemoryGlobal2.variablesNames3();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(tValue10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertNotNull(jsonValue55);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(tValueArray66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertNotNull(jsonValue73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(tValueArray84);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertNotNull(tValue88);
        org.junit.Assert.assertNotNull(strSet91);
        org.junit.Assert.assertNull(tValue93);
        org.junit.Assert.assertNotNull(trie94);
    }

    @Test
    public void test835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test835");
        net.sourceforge.plantuml.tim.builtin.Substr substr0 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent2 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib4 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower6 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = lower6.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = getStdlib4.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean14 = percent2.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean15 = substr0.canCover(0, (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.TContext tContext16 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal17 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean18 = tMemoryGlobal17.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie19 = tMemoryGlobal17.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature21 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext22 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal23 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean24 = tMemoryGlobal23.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie25 = tMemoryGlobal23.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack26 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition27 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile28 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack26, codePosition27);
        tMemoryGlobal23.addWhile(executionContextWhile28);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach30 = tMemoryGlobal23.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated31 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline32 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext33 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal34 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean35 = tMemoryGlobal34.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated36 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign37 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext38 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory39 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated40 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue42 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue43 = jsonValue42.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue42);
        boolean boolean45 = jsonValue42.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue42);
        boolean boolean47 = tValue46.toBoolean();
        boolean boolean48 = tValue46.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue50 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = jsonValue50.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue50);
        boolean boolean53 = jsonValue50.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue54 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue50);
        net.sourceforge.plantuml.json.JsonValue jsonValue56 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue57 = jsonValue56.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue56);
        boolean boolean59 = jsonValue56.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue60 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue56);
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = tValue54.dividedBy(tValue60);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray62 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue46, tValue61 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList63 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean64 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList63, tValueArray62);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap65 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue66 = leftAlign37.executeReturnFunction(tContext38, tMemory39, stringLocated40, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList63, strMap65);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap67 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue68 = breakline32.executeReturnFunction(tContext33, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal34, stringLocated36, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList63, strMap67);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap69 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = feature21.executeReturnFunction(tContext22, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal23, stringLocated31, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList63, strMap69);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap71 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue72 = substr0.executeReturnFunction(tContext16, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal17, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList63, strMap71);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach73 = tMemoryGlobal17.peekForeach();
        tMemoryGlobal17.removeVariable("ZP8=\n");
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(trie19);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(trie25);
        org.junit.Assert.assertNotNull(executionContextWhile28);
        org.junit.Assert.assertNull(executionContextForeach30);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(jsonValue42);
        org.junit.Assert.assertNotNull(jsonValue43);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(jsonValue50);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(tValue54);
        org.junit.Assert.assertNotNull(jsonValue56);
        org.junit.Assert.assertNotNull(jsonValue57);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(tValue60);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertNotNull(tValueArray62);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(tValue66);
        org.junit.Assert.assertNotNull(tValue68);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(tValue72);
        org.junit.Assert.assertNull(executionContextForeach73);
    }

    @Test
    public void test836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test836");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        java.util.Collection<java.lang.String> strCollection5 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        java.util.Collection<java.lang.String> strCollection6 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf7 = null;
        java.lang.String[] strArray8 = new java.lang.String[] {};
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.fromArray(strArray8);
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = net.sourceforge.plantuml.utils.BlocLines.fromArray(strArray8);
        net.sourceforge.plantuml.utils.BlocLines blocLines11 = net.sourceforge.plantuml.utils.BlocLines.fromArray(strArray8);
        net.sourceforge.plantuml.utils.BlocLines blocLines12 = net.sourceforge.plantuml.utils.BlocLines.fromArray(strArray8);
        net.sourceforge.plantuml.command.ParserPass parserPass13 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult14 = uBrexCommandEbnfMultilines0.execute(pSystemEbnf7, blocLines12, parserPass13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.PSystemEbnf.addBlocLines(net.sourceforge.plantuml.utils.BlocLines, String, String)\" because \"diagram\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(strCollection5);
        org.junit.Assert.assertNull(strCollection6);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(blocLines11);
        org.junit.Assert.assertNotNull(blocLines12);
    }

    @Test
    public void test837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test837");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray3 = new net.sourceforge.plantuml.real.Real[] { realOrigin0 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList4 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4, realArray3);
        net.sourceforge.plantuml.real.Real real6 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.Real real8 = real6.addFixed((double) 10L);
        double double9 = real8.getCurrentValue();
        net.sourceforge.plantuml.real.RealOrigin realOrigin10 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real12 = realOrigin10.addAtLeast(0.0d);
        realOrigin10.printCreationStackTrace();
        // The following exception was thrown during execution in test generation
        try {
            real8.ensureBiggerThan((net.sourceforge.plantuml.real.Real) realOrigin10);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realArray3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(real8);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 10.0d + "'", double9 == 10.0d);
        org.junit.Assert.assertNotNull(realOrigin10);
        org.junit.Assert.assertNotNull(real12);
    }

    @Test
    public void test838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test838");
        java.lang.String[] strArray20 = new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration23 = null;
        net.sourceforge.plantuml.style.Style style24 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet25 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam26 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroup eTileRegexGroup27 = new net.sourceforge.plantuml.ebnf.ETileRegexGroup((java.util.List<java.lang.String>) strList21, fontConfiguration23, style24, hColorSet25, iSkinParam26);
        net.sourceforge.plantuml.klimt.geom.MagneticBorder magneticBorder28 = eTileRegexGroup27.getMagneticBorder();
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "[]", "DIRECTION", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "", "[]", "2cGA", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "Empty description", "0", "Declaring an EBNF rule with 1 lines", "Empty description", "85e9d13c615f3114b3e467a327c15cf6", "", "", "\u9eff", "\"hi!\"", "DIRECTION", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(magneticBorder28);
    }

    @Test
    public void test839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test839");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonObject0.get("64ff : 0");
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNull(jsonValue5);
    }

    @Test
    public void test840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test840");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf(100.0f);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test841");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterWhile eaterWhile1 = new net.sourceforge.plantuml.tim.EaterWhile(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean4 = tMemoryGlobal3.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal3.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack6 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition7 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile8 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack6, codePosition7);
        tMemoryGlobal3.addWhile(executionContextWhile8);
        // The following exception was thrown during execution in test generation
        try {
            eaterWhile1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(executionContextWhile8);
    }

    @Test
    public void test842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test842");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        java.lang.String str1 = tokenStack0.toString();
        net.sourceforge.plantuml.tim.expression.TokenIterator tokenIterator2 = tokenStack0.tokenIterator();
        net.sourceforge.plantuml.tim.expression.Knowledge knowledge3 = null;
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated8 = blocLines7.getFirst();
        net.sourceforge.plantuml.tim.EaterForeach eaterForeach9 = new net.sourceforge.plantuml.tim.EaterForeach(stringLocated8);
        net.sourceforge.plantuml.tim.expression.ShuntingYard shuntingYard10 = new net.sourceforge.plantuml.tim.expression.ShuntingYard(tokenIterator2, knowledge3, stringLocated8);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[]" + "'", str1, "[]");
        org.junit.Assert.assertNotNull(tokenIterator2);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(stringLocated8);
    }

    @Test
    public void test843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test843");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation8 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam9 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional10 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8, iSkinParam9);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration11 = null;
        net.sourceforge.plantuml.style.Style style12 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet13 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam14 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot15 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8, fontConfiguration11, style12, hColorSet13, iSkinParam14);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder16 = null;
        double double17 = eTileConcatenation8.getH1(stringBounder16);
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional6.push((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
        org.junit.Assert.assertTrue("'" + double17 + "' != '" + 0.0d + "'", double17 == 0.0d);
    }

    @Test
    public void test844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test844");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore15 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder16 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double17 = eTileLookAheadOrBehind5.getH1(stringBounder16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test845");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.MULTIPLICATION;
        int int1 = tokenOperator0.getPrecedence();
        java.lang.String str2 = tokenOperator0.getDisplay();
        org.junit.Assert.assertNotNull(tokenOperator0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 97 + "'", int1 == 97);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "*" + "'", str2, "*");
    }

    @Test
    public void test846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test846");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie1 = tMemoryGlobal0.variablesNames3();
        tMemoryGlobal0.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf5 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        tMemoryGlobal0.addIf(executionContextIf5);
        executionContextIf5.setHasBeenBurn(true);
        org.junit.Assert.assertNotNull(trie1);
        org.junit.Assert.assertNotNull(executionContextIf5);
    }

    @Test
    public void test847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test847");
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler0 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        net.sourceforge.plantuml.json.JsonObject jsonObject1 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject1.add("CLOSE_PAREN_MATH{}", jsonValue3);
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject6.add("CLOSE_PAREN_MATH{}", jsonValue8);
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = jsonObject9.asObject();
        boolean boolean13 = jsonObject9.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject14 = jsonObject1.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject9);
        net.sourceforge.plantuml.json.JsonObject jsonObject17 = jsonObject9.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        net.sourceforge.plantuml.json.JsonObject jsonObject18 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject21 = jsonObject18.add("CLOSE_PAREN_MATH{}", jsonValue20);
        net.sourceforge.plantuml.json.JsonObject jsonObject22 = jsonObject17.deepMerge(jsonObject18);
        net.sourceforge.plantuml.json.JsonObject jsonObject25 = jsonObject22.add("[]", "ZP8A");
        defaultHandler0.startObjectName(jsonObject22);
        defaultHandler0.endBoolean(false);
        defaultHandler0.startNumber();
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertNotNull(jsonObject10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(jsonObject14);
        org.junit.Assert.assertNotNull(jsonObject17);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonObject21);
        org.junit.Assert.assertNotNull(jsonObject22);
        org.junit.Assert.assertNotNull(jsonObject25);
    }

    @Test
    public void test848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test848");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder1 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor2 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone3 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder4 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder1, stringCompressor2, (net.sourceforge.plantuml.code.Compression) compressionNone3);
        net.sourceforge.plantuml.code.CompressionNone compressionNone6 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray11 = compressionNone6.compress(byteArray10);
        byte[] byteArray12 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray11);
        net.sourceforge.plantuml.code.ByteArray byteArray13 = compressionNone3.decompress(byteArray11);
        java.lang.String str14 = asciiEncoderHex0.encode(byteArray11);
        org.junit.Assert.assertNotNull(transcoder4);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "0a640a" + "'", str14, "0a640a");
    }

    @Test
    public void test849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test849");
        net.sourceforge.plantuml.utils.Position position0 = net.sourceforge.plantuml.utils.Position.BOTTOM;
        net.sourceforge.plantuml.klimt.geom.Rankdir rankdir1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Position position2 = position0.withRankdir(rankdir1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + position0 + "' != '" + net.sourceforge.plantuml.utils.Position.BOTTOM + "'", position0.equals(net.sourceforge.plantuml.utils.Position.BOTTOM));
    }

    @Test
    public void test850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test850");
        net.sourceforge.plantuml.tim.builtin.Now now0 = new net.sourceforge.plantuml.tim.builtin.Now();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach4 = tMemoryGlobal2.pollForeach();
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines6.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = blocLines8.getFirst();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue10 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean13 = tMemoryGlobal12.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie14 = tMemoryGlobal12.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack15 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition16 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile17 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack15, codePosition16);
        tMemoryGlobal12.addWhile(executionContextWhile17);
        net.sourceforge.plantuml.text.StringLocated stringLocated19 = null;
        net.sourceforge.plantuml.tim.builtin.IntVal intVal20 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext21 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory22 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated23 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature24 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext25 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal26 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean27 = tMemoryGlobal26.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie28 = tMemoryGlobal26.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack29 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition30 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile31 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack29, codePosition30);
        tMemoryGlobal26.addWhile(executionContextWhile31);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach33 = tMemoryGlobal26.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated34 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline35 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext36 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal37 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean38 = tMemoryGlobal37.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated39 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign40 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext41 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory42 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated43 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue45 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = jsonValue45.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue45);
        boolean boolean48 = jsonValue45.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue45);
        boolean boolean50 = tValue49.toBoolean();
        boolean boolean51 = tValue49.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = jsonValue53.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue53);
        boolean boolean56 = jsonValue53.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue53);
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = jsonValue59.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue59);
        boolean boolean62 = jsonValue59.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue63 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue59);
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = tValue57.dividedBy(tValue63);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray65 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue49, tValue64 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList66 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean67 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, tValueArray65);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap68 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = leftAlign40.executeReturnFunction(tContext41, tMemory42, stringLocated43, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap68);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap70 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = breakline35.executeReturnFunction(tContext36, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal37, stringLocated39, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap72 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = feature24.executeReturnFunction(tContext25, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal26, stringLocated34, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap72);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap74 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = intVal20.executeReturnFunction(tContext21, tMemory22, stringLocated23, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap74);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap76 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = getVariableValue10.executeReturnFunction(tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, stringLocated19, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap76);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap78 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue79 = now0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated9, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList66, strMap78);
        net.sourceforge.plantuml.tim.EaterAffectation eaterAffectation80 = new net.sourceforge.plantuml.tim.EaterAffectation(stringLocated9);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertNull(executionContextForeach4);
        org.junit.Assert.assertNotNull(blocLines6);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertNotNull(stringLocated9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(trie14);
        org.junit.Assert.assertNotNull(executionContextWhile17);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(trie28);
        org.junit.Assert.assertNotNull(executionContextWhile31);
        org.junit.Assert.assertNull(executionContextForeach33);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(jsonValue45);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(tValue49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(tValue63);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(tValueArray65);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(tValue79);
    }

    @Test
    public void test851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test851");
        net.sourceforge.plantuml.code.CompressionZlibAttic compressionZlibAttic0 = new net.sourceforge.plantuml.code.CompressionZlibAttic();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        java.lang.String str7 = net.sourceforge.plantuml.utils.SignatureUtils.toString(byteArray3);
        byte[] byteArray8 = compressionZlibAttic0.compress(byteArray3);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "PFy0" + "'", str7, "PFy0");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 75, (byte) -7, (byte) 15, (byte) 0 });
    }

    @Test
    public void test852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test852");
        net.sourceforge.plantuml.tim.builtin.Upper upper0 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet5 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean6 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet5, strArray4);
        boolean boolean7 = upper0.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet5);
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal9 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf10 = tMemoryGlobal9.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated11 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign12 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory14 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated15 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue17 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue18 = jsonValue17.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue17);
        boolean boolean20 = jsonValue17.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue21 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue17);
        boolean boolean22 = tValue21.toBoolean();
        boolean boolean23 = tValue21.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = jsonValue25.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue25);
        boolean boolean28 = jsonValue25.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue29 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue25);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = jsonValue31.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue31);
        boolean boolean34 = jsonValue31.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue35 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue31);
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = tValue29.dividedBy(tValue35);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray37 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue21, tValue36 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList38 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean39 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList38, tValueArray37);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap40 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = leftAlign12.executeReturnFunction(tContext13, tMemory14, stringLocated15, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList38, strMap40);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap42 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = upper0.executeReturnFunction(tContext8, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal9, stringLocated11, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList38, strMap42);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile44 = tMemoryGlobal9.pollWhile();
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = tMemoryGlobal9.getVariable("[]");
        tMemoryGlobal9.removeVariable("\u9eff");
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap49 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.TMemoryLocal tMemoryLocal50 = new net.sourceforge.plantuml.tim.TMemoryLocal(tMemoryGlobal9, strMap49);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Map.size()\" because \"m\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(executionContextIf10);
        org.junit.Assert.assertNotNull(jsonValue17);
        org.junit.Assert.assertNotNull(jsonValue18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(tValue21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(tValue29);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(tValue35);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValueArray37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertNull(executionContextWhile44);
        org.junit.Assert.assertNull(tValue46);
    }

    @Test
    public void test853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test853");
        net.sourceforge.plantuml.tim.builtin.LogicalOr logicalOr0 = new net.sourceforge.plantuml.tim.builtin.LogicalOr();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline2 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean5 = tMemoryGlobal4.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign7 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory9 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated10 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue12);
        boolean boolean17 = tValue16.toBoolean();
        boolean boolean18 = tValue16.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray32 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue16, tValue31 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList33 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, tValueArray32);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap35 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = leftAlign7.executeReturnFunction(tContext8, tMemory9, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, strMap35);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap37 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = breakline2.executeReturnFunction(tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, stringLocated6, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, strMap37);
        net.sourceforge.plantuml.text.StringLocated stringLocated39 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline40 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext41 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal42 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean43 = tMemoryGlobal42.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated44 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign45 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext46 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory47 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated48 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue50 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = jsonValue50.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue50);
        boolean boolean53 = jsonValue50.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue54 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue50);
        boolean boolean55 = tValue54.toBoolean();
        boolean boolean56 = tValue54.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = jsonValue58.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue58);
        boolean boolean61 = jsonValue58.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue58);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue65 = jsonValue64.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue64);
        boolean boolean67 = jsonValue64.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue68 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue64);
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = tValue62.dividedBy(tValue68);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray70 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue54, tValue69 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList71 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean72 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, tValueArray70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap73 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue74 = leftAlign45.executeReturnFunction(tContext46, tMemory47, stringLocated48, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap73);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap75 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = breakline40.executeReturnFunction(tContext41, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal42, stringLocated44, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap75);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap77 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue78 = logicalOr0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, stringLocated39, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap77);
        net.sourceforge.plantuml.json.JsonValue jsonValue81 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue82 = jsonValue81.cloneMe();
        boolean boolean83 = jsonValue81.isNull();
        boolean boolean84 = jsonValue81.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition85 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach86 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue81, codePosition85);
        tMemoryGlobal4.addForeach(executionContextForeach86);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(tValue16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(tValueArray32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(jsonValue50);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(tValue54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertNotNull(jsonValue65);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertNotNull(tValue68);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValueArray70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertNotNull(tValue74);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(tValue78);
        org.junit.Assert.assertNotNull(jsonValue81);
        org.junit.Assert.assertNotNull(jsonValue82);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertNotNull(executionContextForeach86);
    }

    @Test
    public void test854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test854");
        net.sourceforge.plantuml.tim.builtin.LoadJson loadJson0 = new net.sourceforge.plantuml.tim.builtin.LoadJson();
        net.sourceforge.plantuml.tim.builtin.GetCurrentTheme getCurrentTheme2 = new net.sourceforge.plantuml.tim.builtin.GetCurrentTheme();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction4 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar6 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        net.sourceforge.plantuml.tim.builtin.Lower lower8 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet12 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet12, strArray11);
        boolean boolean14 = lower8.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet12);
        net.sourceforge.plantuml.tim.builtin.Upper upper16 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray20 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet21 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet21, strArray20);
        boolean boolean23 = upper16.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean24 = lower8.canCover(100, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean25 = dollar6.canCover(1, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean26 = stringFunction4.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet21);
        boolean boolean27 = getCurrentTheme2.canCover((int) (byte) 0, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean28 = loadJson0.canCover((int) (short) 10, (java.util.Set<java.lang.String>) strSet21);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test855");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex1 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor2 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder3 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor4 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone5 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder6 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder3, stringCompressor4, (net.sourceforge.plantuml.code.Compression) compressionNone5);
        net.sourceforge.plantuml.code.CompressionNone compressionNone8 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray13 = compressionNone8.compress(byteArray12);
        byte[] byteArray14 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray13);
        net.sourceforge.plantuml.code.ByteArray byteArray15 = compressionNone5.decompress(byteArray13);
        net.sourceforge.plantuml.code.Transcoder transcoder16 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex1, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor2, (net.sourceforge.plantuml.code.Compression) compressionNone5);
        java.lang.String str18 = diagramSourceCompressor2.compress("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str20 = diagramSourceCompressor2.decompress("");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip21 = new net.sourceforge.plantuml.code.CompressionGZip();
        net.sourceforge.plantuml.code.Transcoder transcoder22 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex0, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor2, (net.sourceforge.plantuml.code.Compression) compressionGZip21);
        byte[] byteArray24 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw("\u9eff");
        char[] charArray27 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray24, (int) '0', 1);
        java.lang.String str28 = asciiEncoderHex0.encode(byteArray24);
        byte[] byteArray30 = asciiEncoderHex0.decode("#");
        org.junit.Assert.assertNotNull(transcoder6);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertNotNull(transcoder16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str18, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNotNull(transcoder22);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertNotNull(charArray27);
// flaky "7) test855(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertArrayEquals(charArray27, new char[] { 'f', 'Q', '=', '=' });
// flaky "3) test855(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str28 + "' != '" + "7aa78884d121601dfbd289d6c74fc19e3adf57bc19d01daef113f4700fa5bdb277246ed89361f66b56e4c1d83f811ea07d09145b21a34649a471eeeda9d92375" + "'", str28, "7aa78884d121601dfbd289d6c74fc19e3adf57bc19d01daef113f4700fa5bdb277246ed89361f66b56e4c1d83f811ea07d09145b21a34649a471eeeda9d92375");
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
    }

    @Test
    public void test856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test856");
        java.lang.String str1 = net.sourceforge.plantuml.utils.CharHidder.addTileAtBegin("\u9eff");
// flaky "8) test856(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\u9eff" + "'", str1, "\u9eff");
    }

    @Test
    public void test857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test857");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        char char5 = blocLines2.getLastChar();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '!' + "'", char5 == '!');
    }

    @Test
    public void test858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test858");
        net.sourceforge.plantuml.code.AsciiEncoderBase64 asciiEncoderBase64_0 = new net.sourceforge.plantuml.code.AsciiEncoderBase64();
        net.sourceforge.plantuml.code.CompressionNone compressionNone2 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray7 = compressionNone2.compress(byteArray6);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray7);
        java.lang.String str9 = asciiEncoderBase64_0.encode(byteArray8);
        byte[] byteArray11 = asciiEncoderBase64_0.decode("rr5nEOYOVfCnc0DZua69pW00");
        byte[] byteArray14 = new byte[] { (byte) -1, (byte) 100 };
        java.lang.String str15 = asciiEncoderBase64_0.encode(byteArray14);
        net.sourceforge.plantuml.code.AsciiEncoderFinalZeros asciiEncoderFinalZeros16 = new net.sourceforge.plantuml.code.AsciiEncoderFinalZeros();
        byte[] byteArray19 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray22 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray19, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray23 = net.sourceforge.plantuml.code.ByteArray.from(byteArray19);
        byte[] byteArray24 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray19);
        java.lang.String str25 = asciiEncoderFinalZeros16.encode(byteArray24);
        java.lang.String str26 = asciiEncoderBase64_0.encode(byteArray24);
        byte[] byteArray28 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw("\u9eff");
        char[] charArray31 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray28, (int) '0', 1);
        java.lang.String str32 = asciiEncoderBase64_0.encode(byteArray28);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA" + "'", str9, "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) -82, (byte) -66, (byte) 103, (byte) 16, (byte) -26, (byte) 14, (byte) 85, (byte) -16, (byte) -89, (byte) 115, (byte) 64, (byte) -39, (byte) -71, (byte) -82, (byte) -67, (byte) -91, (byte) 109, (byte) 52 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -1, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "_2QA" + "'", str15, "_2QA");
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray22);
        org.junit.Assert.assertArrayEquals(charArray22, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" + "'", str25, "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "L7-Hza4Lh7vmg3wzOH9glR2h-YRHDh9WJgqVYgm9omnRA7TPn3xJbD9u3f8Qx8TD7B4vtGL03i10Gvzf74tQxgAA" + "'", str26, "L7-Hza4Lh7vmg3wzOH9glR2h-YRHDh9WJgqVYgm9omnRA7TPn3xJbD9u3f8Qx8TD7B4vtGL03i10Gvzf74tQxgAA");
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertNotNull(charArray31);
// flaky "9) test858(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertArrayEquals(charArray31, new char[] { 'f', 'Q', '=', '=' });
// flaky "4) test858(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str32 + "' != '" + "eqeIhNEhYB370onWx0_BnjrfV7wZ0B2u8RP0cA-lvbJ3JG7Yk2H2a1bkwdg_gR6gfQkUWyGjRkmkce7tqdkjdQAA" + "'", str32, "eqeIhNEhYB370onWx0_BnjrfV7wZ0B2u8RP0cA-lvbJ3JG7Yk2H2a1bkwdg_gR6gfQkUWyGjRkmkce7tqdkjdQAA");
    }

    @Test
    public void test859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test859");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower4 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = lower4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = getStdlib2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean12 = percent0.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet8);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie16 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal14.variablesNames3();
        net.sourceforge.plantuml.tim.StringEater stringEater19 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = stringEater19.getStringLocated();
        net.sourceforge.plantuml.tim.builtin.Substr substr21 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent23 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib25 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower27 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray30 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet31 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet31, strArray30);
        boolean boolean33 = lower27.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean34 = getStdlib25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet31);
        boolean boolean35 = percent23.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet31);
        boolean boolean36 = substr21.canCover(0, (java.util.Set<java.lang.String>) strSet31);
        net.sourceforge.plantuml.tim.TContext tContext37 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal38 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean39 = tMemoryGlobal38.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie40 = tMemoryGlobal38.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature42 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal44 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean45 = tMemoryGlobal44.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie46 = tMemoryGlobal44.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack47 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition48 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack47, codePosition48);
        tMemoryGlobal44.addWhile(executionContextWhile49);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach51 = tMemoryGlobal44.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated52 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline53 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext54 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal55 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean56 = tMemoryGlobal55.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign58 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext59 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory60 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue63 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue64 = jsonValue63.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue63);
        boolean boolean66 = jsonValue63.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue63);
        boolean boolean68 = tValue67.toBoolean();
        boolean boolean69 = tValue67.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue71 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue72 = jsonValue71.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue71);
        boolean boolean74 = jsonValue71.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue71);
        net.sourceforge.plantuml.json.JsonValue jsonValue77 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = jsonValue77.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue77);
        boolean boolean80 = jsonValue77.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue81 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue77);
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = tValue75.dividedBy(tValue81);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray83 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue67, tValue82 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList84 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean85 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, tValueArray83);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = leftAlign58.executeReturnFunction(tContext59, tMemory60, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap86);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap88 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = breakline53.executeReturnFunction(tContext54, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal55, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap88);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = feature42.executeReturnFunction(tContext43, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal44, stringLocated52, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = substr21.executeReturnFunction(tContext37, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal38, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = percent0.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList84, strMap94);
        net.sourceforge.plantuml.tim.EaterDeclareReturnFunction eaterDeclareReturnFunction96 = new net.sourceforge.plantuml.tim.EaterDeclareReturnFunction(stringLocated20);
        net.sourceforge.plantuml.tim.EaterDeclareProcedure eaterDeclareProcedure97 = new net.sourceforge.plantuml.tim.EaterDeclareProcedure(stringLocated20);
        java.lang.String str98 = eaterDeclareProcedure97.eatAndGetNumber();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(trie16);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocated20);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(trie40);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(trie46);
        org.junit.Assert.assertNotNull(executionContextWhile49);
        org.junit.Assert.assertNull(executionContextForeach51);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(jsonValue63);
        org.junit.Assert.assertNotNull(jsonValue64);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(jsonValue71);
        org.junit.Assert.assertNotNull(jsonValue72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(jsonValue77);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(tValue81);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValueArray83);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(tValue87);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue91);
        org.junit.Assert.assertNotNull(tValue93);
        org.junit.Assert.assertNotNull(tValue95);
        org.junit.Assert.assertEquals("'" + str98 + "' != '" + "" + "'", str98, "");
    }

    @Test
    public void test860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test860");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = blocLines3.getFirst();
        net.sourceforge.plantuml.tim.EaterLegacyDefineLong eaterLegacyDefineLong5 = new net.sourceforge.plantuml.tim.EaterLegacyDefineLong(stringLocated4);
        net.sourceforge.plantuml.nio.PathSystem pathSystem6 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme7 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated4, pathSystem6);
        net.sourceforge.plantuml.tim.EaterImport eaterImport8 = new net.sourceforge.plantuml.tim.EaterImport(stringLocated4);
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocated4);
    }

    @Test
    public void test861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test861");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder15 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double16 = eTileNot14.getWidth(stringBounder15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.font\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test862");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createSE((double) 'a');
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test863");
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue0 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.builtin.AlwaysFalse alwaysFalse2 = new net.sourceforge.plantuml.tim.builtin.AlwaysFalse();
        net.sourceforge.plantuml.tim.builtin.JsonRemove jsonRemove4 = new net.sourceforge.plantuml.tim.builtin.JsonRemove();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar6 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        net.sourceforge.plantuml.tim.builtin.Lower lower8 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet12 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet12, strArray11);
        boolean boolean14 = lower8.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet12);
        net.sourceforge.plantuml.tim.builtin.Upper upper16 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray20 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet21 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet21, strArray20);
        boolean boolean23 = upper16.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean24 = lower8.canCover(100, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean25 = dollar6.canCover(1, (java.util.Set<java.lang.String>) strSet21);
        boolean boolean26 = jsonRemove4.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet21);
        net.sourceforge.plantuml.tim.builtin.Lower lower28 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray31 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet32 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean33 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet32, strArray31);
        boolean boolean34 = lower28.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet32);
        boolean boolean35 = jsonRemove4.canCover((int) (short) -1, (java.util.Set<java.lang.String>) strSet32);
        boolean boolean36 = alwaysFalse2.canCover((int) (short) 0, (java.util.Set<java.lang.String>) strSet32);
        boolean boolean37 = setVariableValue0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet32);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test864");
        net.sourceforge.plantuml.tim.builtin.Lower lower0 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray3 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet4 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet4, strArray3);
        boolean boolean6 = lower0.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet4);
        net.sourceforge.plantuml.tim.builtin.Upper upper8 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet13 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean14 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet13, strArray12);
        boolean boolean15 = upper8.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet13);
        boolean boolean16 = lower0.canCover(100, (java.util.Set<java.lang.String>) strSet13);
        boolean boolean17 = lower0.isUnquoted();
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test865");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration4 = null;
        net.sourceforge.plantuml.style.Style style5 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet6 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut8 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration4, style5, hColorSet6, iSkinParam7);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration9 = null;
        net.sourceforge.plantuml.style.Style style10 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet11 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam12 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut13 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration9, style10, hColorSet11, iSkinParam12);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic14 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileRegexGroupAllBut13.drawU(uGraphic14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
    }

    @Test
    public void test866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test866");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray6 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        int int8 = byteArray6.getByteAt(1);
        java.lang.String str9 = byteArray6.toUPF9String();
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
// flaky "10) test866(net.sourceforge.plantuml.randoop.RegressionTest1)":         org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\u9eff" + "'", str9, "\u9eff");
    }

    @Test
    public void test867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test867");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor1 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder2 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor3 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone4 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder5 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder2, stringCompressor3, (net.sourceforge.plantuml.code.Compression) compressionNone4);
        net.sourceforge.plantuml.code.CompressionNone compressionNone7 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray12 = compressionNone7.compress(byteArray11);
        byte[] byteArray13 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray12);
        net.sourceforge.plantuml.code.ByteArray byteArray14 = compressionNone4.decompress(byteArray12);
        net.sourceforge.plantuml.code.Transcoder transcoder15 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex0, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor1, (net.sourceforge.plantuml.code.Compression) compressionNone4);
        java.lang.String str17 = diagramSourceCompressor1.decompress("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str19 = diagramSourceCompressor1.compress("2cGA");
        java.lang.String str21 = diagramSourceCompressor1.decompress("ZP8A");
        org.junit.Assert.assertNotNull(transcoder5);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(transcoder15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "2cGA" + "'", str19, "2cGA");
    }

    @Test
    public void test868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test868");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileConcatenation0.getH1(stringBounder8);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic10 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileConcatenation0.drawU(uGraphic10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test869");
        net.sourceforge.plantuml.tim.builtin.Backslash backslash0 = new net.sourceforge.plantuml.tim.builtin.Backslash();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator2 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList3 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment4 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator2, stringLocatedList3);
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal6 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie7 = tMemoryGlobal6.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet8 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray9 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList10 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList10, stringLocatedArray9);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure12 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment4, tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, functionsSet8, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList10);
        net.sourceforge.plantuml.utils.BlocLines blocLines14 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines16 = blocLines14.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated17 = blocLines16.getFirst();
        net.sourceforge.plantuml.tim.builtin.IntVal intVal18 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature22 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext23 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal24 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean25 = tMemoryGlobal24.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie26 = tMemoryGlobal24.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack27 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition28 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile29 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack27, codePosition28);
        tMemoryGlobal24.addWhile(executionContextWhile29);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach31 = tMemoryGlobal24.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated32 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline33 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext34 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal35 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean36 = tMemoryGlobal35.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated37 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign38 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext39 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory40 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue43 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue44 = jsonValue43.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue43);
        boolean boolean46 = jsonValue43.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue43);
        boolean boolean48 = tValue47.toBoolean();
        boolean boolean49 = tValue47.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = jsonValue51.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue51);
        boolean boolean54 = jsonValue51.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue51);
        net.sourceforge.plantuml.json.JsonValue jsonValue57 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue58 = jsonValue57.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue57);
        boolean boolean60 = jsonValue57.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue57);
        net.sourceforge.plantuml.tim.expression.TValue tValue62 = tValue55.dividedBy(tValue61);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray63 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue47, tValue62 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList64 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean65 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, tValueArray63);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap66 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = leftAlign38.executeReturnFunction(tContext39, tMemory40, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap66);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap68 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue69 = breakline33.executeReturnFunction(tContext34, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal35, stringLocated37, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap68);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap70 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = feature22.executeReturnFunction(tContext23, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal24, stringLocated32, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap72 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = intVal18.executeReturnFunction(tContext19, tMemory20, stringLocated21, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap72);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap74 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = backslash0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, stringLocated17, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList64, strMap74);
        java.util.Set<java.lang.String> strSet77 = null;
        boolean boolean78 = backslash0.canCover(100, strSet77);
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(stringLocatedArray9);
        org.junit.Assert.assertArrayEquals(stringLocatedArray9, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(blocLines14);
        org.junit.Assert.assertNotNull(blocLines16);
        org.junit.Assert.assertNotNull(stringLocated17);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(trie26);
        org.junit.Assert.assertNotNull(executionContextWhile29);
        org.junit.Assert.assertNull(executionContextForeach31);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(jsonValue43);
        org.junit.Assert.assertNotNull(jsonValue44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(tValue55);
        org.junit.Assert.assertNotNull(jsonValue57);
        org.junit.Assert.assertNotNull(jsonValue58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertNotNull(tValue62);
        org.junit.Assert.assertNotNull(tValueArray63);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertNotNull(tValue69);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
    }

    @Test
    public void test870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test870");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.text.StringLocated stringLocated1 = null;
        tokenStack0.guessFunctions(stringLocated1);
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.text.StringLocated stringLocated8 = blocLines7.getFirst();
        net.sourceforge.plantuml.tim.EaterException eaterException9 = new net.sourceforge.plantuml.tim.EaterException("Adding an EBNF documentation comment with 1 lines of text", stringLocated8);
        net.sourceforge.plantuml.tim.EaterDumpMemory eaterDumpMemory10 = new net.sourceforge.plantuml.tim.EaterDumpMemory(stringLocated8);
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator12 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList13 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment14 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator12, stringLocatedList13);
        net.sourceforge.plantuml.tim.TContext tContext15 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal16 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal16.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet18 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray19 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList20 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList20, stringLocatedArray19);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure22 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment14, tContext15, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal16, functionsSet18, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList20);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue23 = tokenStack0.getResult(stringLocated8, tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.TContext.asKnowledge(net.sourceforge.plantuml.tim.TMemory, net.sourceforge.plantuml.utils.LineLocation)\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(stringLocated8);
        org.junit.Assert.assertNotNull(trie17);
        org.junit.Assert.assertNotNull(stringLocatedArray19);
        org.junit.Assert.assertArrayEquals(stringLocatedArray19, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test871");
        boolean boolean2 = net.sourceforge.plantuml.tim.VariableManager.justAfterBackslashN("L7-Hza4Lh7vmg3wzOH9glR2h-YRHDh9WJgqVYgm9omnRA7TPn3xJbD9u3f8Qx8TD7B4vtGL03i10Gvzf74tQxgAA", 2);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test872");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile4 = tMemoryGlobal0.pollWhile();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertNull(executionContextWhile4);
    }

    @Test
    public void test873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test873");
        net.sourceforge.plantuml.tim.builtin.JsonRemove jsonRemove0 = new net.sourceforge.plantuml.tim.builtin.JsonRemove();
        net.sourceforge.plantuml.tim.builtin.IsLight isLight2 = new net.sourceforge.plantuml.tim.builtin.IsLight();
        java.util.Set<java.lang.String> strSet4 = null;
        boolean boolean5 = isLight2.canCover((int) '4', strSet4);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign7 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue9 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib11 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower13 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray16 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet17 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean18 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet17, strArray16);
        boolean boolean19 = lower13.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean20 = getStdlib11.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean21 = getVariableValue9.canCover((int) '4', (java.util.Set<java.lang.String>) strSet17);
        boolean boolean22 = leftAlign7.canCover(1048576, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean23 = isLight2.canCover(94, (java.util.Set<java.lang.String>) strSet17);
        boolean boolean24 = jsonRemove0.canCover(0, (java.util.Set<java.lang.String>) strSet17);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test874");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.expandsNewline(false);
        java.lang.String str8 = blocLines7.toString();
        net.sourceforge.plantuml.command.MultilinesStrategy multilinesStrategy9 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines7.cleanList(multilinesStrategy9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.command.MultilinesStrategy.cleanList(java.util.List)\" because \"strategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[(SL) hi!]" + "'", str8, "[(SL) hi!]");
    }

    @Test
    public void test875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test875");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie1 = tMemoryGlobal0.variablesNames3();
        tMemoryGlobal0.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf5 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        tMemoryGlobal0.addIf(executionContextIf5);
        net.sourceforge.plantuml.tim.expression.TValue tValue8 = tMemoryGlobal0.getVariable("2cGA");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf9 = tMemoryGlobal0.pollIf();
        org.junit.Assert.assertNotNull(trie1);
        org.junit.Assert.assertNotNull(executionContextIf5);
        org.junit.Assert.assertNull(tValue8);
        org.junit.Assert.assertNotNull(executionContextIf9);
    }

    @Test
    public void test876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test876");
        net.sourceforge.plantuml.utils.Direction direction1 = net.sourceforge.plantuml.utils.Direction.fromChar('?');
        org.junit.Assert.assertTrue("'" + direction1 + "' != '" + net.sourceforge.plantuml.utils.Direction.DOWN + "'", direction1.equals(net.sourceforge.plantuml.utils.Direction.DOWN));
    }

    @Test
    public void test877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test877");
        net.sourceforge.plantuml.tim.builtin.Breakline breakline0 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        java.lang.String[] strArray34 = new java.lang.String[] { "ymzmzOiFS0m2ahwE8HxLohK0", "rr5nEOYOVfCnc0DZua69pW00", "0", "85e9d13c615f3114b3e467a327c15cf6", "L7-Hza4Lh7vmg3wzOH9glR2h-YRHDh9WJgqVYgm9omnRA7TPn3xJbD9u3f8Qx8TD7B4vtGL03i10Gvzf74tQxgAA", "\u2052", "CLOSE_PAREN_MATH{}", "\u9eff", "OPEN_PAREN_MATH{#}", "PFy0", "0", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "#", "\u9eff/10 []", "XzJRQQ==", "PFy0\n", "0", "XzJRQQ==", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", "PFy0", "DIRECTION", "PFy", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", "PFy0\n", "net.sourceforge.plantuml.code.NoPlantumlCompressionException", "", "rr5nEOYOVfCnc0DZua69pW00", "L7-Hza4Lh7vmg3wzOH9glR2h-YRHDh9WJgqVYgm9omnRA7TPn3xJbD9u3f8Qx8TD7B4vtGL03i10Gvzf74tQxgAA", "0a640a", "cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e", "OPEN_PAREN_MATH{#}", "85e9d13c615f3114b3e467a327c15cf6" };
        java.util.LinkedHashSet<java.lang.String> strSet35 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean36 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet35, strArray34);
        boolean boolean37 = breakline0.canCover((int) '?', (java.util.Set<java.lang.String>) strSet35);
        org.junit.Assert.assertNotNull(strArray34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test878");
        net.sourceforge.plantuml.tim.builtin.JsonAdd jsonAdd0 = new net.sourceforge.plantuml.tim.builtin.JsonAdd();
    }

    @Test
    public void test879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test879");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.color.HColor hColor10 = null;
        net.sourceforge.plantuml.ebnf.ETileWithCircles eTileWithCircles11 = new net.sourceforge.plantuml.ebnf.ETileWithCircles((net.sourceforge.plantuml.ebnf.ETile) eTileOptional2_9, hColor10);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder12 = null;
        double double13 = eTileWithCircles11.getH1(stringBounder12);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder14 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double15 = eTileWithCircles11.getWidth(stringBounder14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double13 + "' != '" + 10.0d + "'", double13 == 10.0d);
    }

    @Test
    public void test880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test880");
        net.sourceforge.plantuml.tim.builtin.Getenv getenv0 = new net.sourceforge.plantuml.tim.builtin.Getenv();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib2 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction4 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower6 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = lower6.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = stringFunction4.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean14 = getStdlib2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean15 = getenv0.canCover((int) '0', (java.util.Set<java.lang.String>) strSet10);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test881");
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler0 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        net.sourceforge.plantuml.json.JsonObject jsonObject1 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject1.add("CLOSE_PAREN_MATH{}", jsonValue3);
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject6.add("CLOSE_PAREN_MATH{}", jsonValue8);
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = jsonObject9.asObject();
        boolean boolean13 = jsonObject9.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject14 = jsonObject1.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject9);
        net.sourceforge.plantuml.json.JsonObject jsonObject17 = jsonObject9.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        net.sourceforge.plantuml.json.JsonObject jsonObject18 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject21 = jsonObject18.add("CLOSE_PAREN_MATH{}", jsonValue20);
        net.sourceforge.plantuml.json.JsonObject jsonObject22 = jsonObject17.deepMerge(jsonObject18);
        net.sourceforge.plantuml.json.JsonObject jsonObject25 = jsonObject22.add("[]", "ZP8A");
        defaultHandler0.startObjectName(jsonObject22);
        int[] intArray33 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray34 = net.sourceforge.plantuml.json.Json.array(intArray33);
        net.sourceforge.plantuml.json.JsonArray jsonArray36 = jsonArray34.add(true);
        net.sourceforge.plantuml.json.JsonArray jsonArray38 = jsonArray36.add(97);
        defaultHandler0.startArrayValue(jsonArray38);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertNotNull(jsonObject10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(jsonObject14);
        org.junit.Assert.assertNotNull(jsonObject17);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonObject21);
        org.junit.Assert.assertNotNull(jsonObject22);
        org.junit.Assert.assertNotNull(jsonObject25);
        org.junit.Assert.assertNotNull(intArray33);
        org.junit.Assert.assertArrayEquals(intArray33, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray34);
        org.junit.Assert.assertNotNull(jsonArray36);
        org.junit.Assert.assertNotNull(jsonArray38);
    }

    @Test
    public void test882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test882");
        net.sourceforge.plantuml.real.Real[] realArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real1 = net.sourceforge.plantuml.real.RealUtils.max(realArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test883");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition1 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile2 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack0, codePosition1);
        java.lang.String str3 = tokenStack0.toString();
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue6 = jsonValue5.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue5);
        boolean boolean8 = jsonValue5.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue9 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue5);
        boolean boolean10 = tValue9.toBoolean();
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue12);
        boolean boolean17 = tValue16.toBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = tValue9.notEquals(tValue16);
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        boolean boolean38 = tValue37.toBoolean();
        boolean boolean39 = tValue37.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue30.equalsOperation(tValue37);
        boolean boolean41 = tValue40.toBoolean();
        int int42 = tValue40.toInt();
        net.sourceforge.plantuml.tim.expression.Token token43 = tValue40.toToken();
        net.sourceforge.plantuml.json.JsonValue jsonValue45 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue46 = jsonValue45.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue45);
        boolean boolean48 = jsonValue45.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue45);
        net.sourceforge.plantuml.json.JsonValue jsonValue51 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = jsonValue51.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue51);
        boolean boolean54 = jsonValue51.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue55 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue51);
        net.sourceforge.plantuml.tim.expression.TValue tValue56 = tValue49.dividedBy(tValue55);
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = tValue40.greaterThanOrEquals(tValue56);
        net.sourceforge.plantuml.tim.expression.TValue tValue58 = tValue18.equalsOperation(tValue40);
        net.sourceforge.plantuml.tim.expression.Token token59 = tValue58.toToken();
        tokenStack0.add(token59);
        org.junit.Assert.assertNotNull(executionContextWhile2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertNotNull(jsonValue6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(tValue9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(tValue16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 1 + "'", int42 == 1);
        org.junit.Assert.assertNotNull(token43);
        org.junit.Assert.assertNotNull(jsonValue45);
        org.junit.Assert.assertNotNull(jsonValue46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(tValue49);
        org.junit.Assert.assertNotNull(jsonValue51);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(tValue55);
        org.junit.Assert.assertNotNull(tValue56);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertNotNull(tValue58);
        org.junit.Assert.assertNotNull(token59);
    }

    @Test
    public void test884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test884");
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
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(jsonValue10);
        org.junit.Assert.assertNotNull(jsonObject11);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonObject16);
        org.junit.Assert.assertNotNull(jsonObject17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(jsonObject21);
        org.junit.Assert.assertNotNull(jsonObject24);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertNotNull(jsonObject28);
        org.junit.Assert.assertNotNull(jsonObject29);
        org.junit.Assert.assertNotNull(jsonObject32);
    }

    @Test
    public void test885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test885");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray3 = new net.sourceforge.plantuml.real.Real[] { realOrigin0 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList4 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4, realArray3);
        net.sourceforge.plantuml.real.Real real6 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.Real real7 = net.sourceforge.plantuml.real.RealUtils.min((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        net.sourceforge.plantuml.real.Real real8 = net.sourceforge.plantuml.real.RealUtils.min((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList4);
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertNotNull(realArray3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(real7);
        org.junit.Assert.assertNotNull(real8);
    }

    @Test
    public void test886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test886");
        net.sourceforge.plantuml.tim.builtin.Hex2dec hex2dec0 = new net.sourceforge.plantuml.tim.builtin.Hex2dec();
        net.sourceforge.plantuml.tim.builtin.Breakline breakline2 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean5 = tMemoryGlobal4.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign7 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory9 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated10 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue16 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue12);
        boolean boolean17 = tValue16.toBoolean();
        boolean boolean18 = tValue16.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        net.sourceforge.plantuml.json.JsonValue jsonValue26 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue27 = jsonValue26.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue26);
        boolean boolean29 = jsonValue26.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue26);
        net.sourceforge.plantuml.tim.expression.TValue tValue31 = tValue24.dividedBy(tValue30);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray32 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue16, tValue31 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList33 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, tValueArray32);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap35 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = leftAlign7.executeReturnFunction(tContext8, tMemory9, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, strMap35);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap37 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = breakline2.executeReturnFunction(tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, stringLocated6, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList33, strMap37);
        net.sourceforge.plantuml.tim.builtin.JsonRemove jsonRemove40 = new net.sourceforge.plantuml.tim.builtin.JsonRemove();
        java.lang.String[] strArray54 = new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" };
        java.util.LinkedHashSet<java.lang.String> strSet55 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean56 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet55, strArray54);
        boolean boolean57 = jsonRemove40.canCover((int) (short) 10, (java.util.Set<java.lang.String>) strSet55);
        boolean boolean58 = breakline2.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet55);
        boolean boolean59 = hex2dec0.canCover((int) '!', (java.util.Set<java.lang.String>) strSet55);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(tValue16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertNotNull(jsonValue26);
        org.junit.Assert.assertNotNull(jsonValue27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(tValue30);
        org.junit.Assert.assertNotNull(tValue31);
        org.junit.Assert.assertNotNull(tValueArray32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(strArray54);
        org.junit.Assert.assertArrayEquals(strArray54, new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" });
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
    }

    @Test
    public void test887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test887");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.removeEmptyLines();
        java.util.List<java.lang.String> strList6 = blocLines5.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.trim();
        net.sourceforge.plantuml.command.CommandControl commandControl9 = uBrexCommandEbnfMultilines0.isValid(blocLines8);
        java.util.Collection<java.lang.String> strCollection10 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensFast();
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertTrue("'" + commandControl9 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl9.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNull(strCollection10);
    }

    @Test
    public void test888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test888");
        net.sourceforge.plantuml.utils.Direction direction1 = net.sourceforge.plantuml.utils.Direction.fromChar('\000');
        org.junit.Assert.assertTrue("'" + direction1 + "' != '" + net.sourceforge.plantuml.utils.Direction.DOWN + "'", direction1.equals(net.sourceforge.plantuml.utils.Direction.DOWN));
    }

    @Test
    public void test889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test889");
        net.sourceforge.plantuml.utils.BoyerMoore boyerMoore1 = new net.sourceforge.plantuml.utils.BoyerMoore("85e9d13c615f3114b3e467a327c15cf6");
    }

    @Test
    public void test890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test890");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation4 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional6 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation4, iSkinParam5);
        eTileConcatenation0.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional6);
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) eTileConcatenation0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        double double10 = eTileConcatenation0.getH2(stringBounder9);
        net.sourceforge.plantuml.klimt.geom.MagneticBorder magneticBorder11 = eTileConcatenation0.getMagneticBorder();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam12 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional13 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam12);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 0.0d + "'", double10 == 0.0d);
        org.junit.Assert.assertNotNull(magneticBorder11);
    }

    @Test
    public void test891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test891");
        net.sourceforge.plantuml.tim.builtin.Strlen strlen0 = new net.sourceforge.plantuml.tim.builtin.Strlen();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie4 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack5 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile7 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack5, codePosition6);
        tMemoryGlobal2.addWhile(executionContextWhile7);
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline10 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal12 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean13 = tMemoryGlobal12.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated14 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign15 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext16 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory17 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue21 = jsonValue20.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue20);
        boolean boolean23 = jsonValue20.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue24 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue20);
        boolean boolean25 = tValue24.toBoolean();
        boolean boolean26 = tValue24.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = jsonValue28.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue28);
        boolean boolean31 = jsonValue28.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue28);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = jsonValue34.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue34);
        boolean boolean37 = jsonValue34.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue34);
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = tValue32.dividedBy(tValue38);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray40 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue24, tValue39 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList41 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean42 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, tValueArray40);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap43 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = leftAlign15.executeReturnFunction(tContext16, tMemory17, stringLocated18, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap43);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap45 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = breakline10.executeReturnFunction(tContext11, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12, stringLocated14, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap45);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap47 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = strlen0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated9, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList41, strMap47);
        net.sourceforge.plantuml.tim.builtin.JsonRemove jsonRemove50 = new net.sourceforge.plantuml.tim.builtin.JsonRemove();
        java.lang.String[] strArray64 = new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" };
        java.util.LinkedHashSet<java.lang.String> strSet65 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean66 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet65, strArray64);
        boolean boolean67 = jsonRemove50.canCover((int) (short) 10, (java.util.Set<java.lang.String>) strSet65);
        boolean boolean68 = strlen0.canCover(1, (java.util.Set<java.lang.String>) strSet65);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(trie4);
        org.junit.Assert.assertNotNull(executionContextWhile7);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(tValue24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertNotNull(tValueArray40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(tValue48);
        org.junit.Assert.assertNotNull(strArray64);
        org.junit.Assert.assertArrayEquals(strArray64, new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" });
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
    }

    @Test
    public void test892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test892");
        net.sourceforge.plantuml.ebnf.ETileEmpty eTileEmpty0 = new net.sourceforge.plantuml.ebnf.ETileEmpty();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileEmpty0.getH2(stringBounder1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind7 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind((net.sourceforge.plantuml.ebnf.ETile) eTileEmpty0, fontConfiguration3, style4, hColorSet5, "PFy0\n");
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder8 = null;
        double double9 = eTileEmpty0.getWidth(stringBounder8);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test893");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.tim.TContext tContext7 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory8 = null;
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet9 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator10 = null;
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory12 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray13 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList14 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList14, stringLocatedArray13);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf16 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator10, tContext11, tMemory12, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList14);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure17 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorIf6, tContext7, tMemory8, functionsSet9, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList14);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.iterator.CodePosition codePosition18 = codeIteratorIf6.getCodePosition();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.getCodePosition()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(stringLocatedArray13);
        org.junit.Assert.assertArrayEquals(stringLocatedArray13, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test894");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value("[] null");
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test895");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.PLAIN_TEXT;
        net.sourceforge.plantuml.json.JsonObject jsonObject2 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject5 = jsonObject2.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean8 = jsonObject5.getBoolean("[]", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = jsonObject5.remove("ZP8A");
        net.sourceforge.plantuml.tim.expression.Token token11 = new net.sourceforge.plantuml.tim.expression.Token('!', tokenType1, (net.sourceforge.plantuml.json.JsonValue) jsonObject10);
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.PLAIN_TEXT + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.PLAIN_TEXT));
        org.junit.Assert.assertNotNull(jsonObject5);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(jsonObject10);
    }

    @Test
    public void test896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test896");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        net.sourceforge.plantuml.json.JsonObject jsonObject7 = jsonObject3.add("64ff", (long) (byte) -1);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject7.remove("");
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = new net.sourceforge.plantuml.json.JsonObject(jsonObject9);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(jsonObject7);
        org.junit.Assert.assertNotNull(jsonObject9);
    }

    @Test
    public void test897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test897");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor1 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        net.sourceforge.plantuml.code.URLEncoder uRLEncoder2 = null;
        net.sourceforge.plantuml.code.StringCompressor stringCompressor3 = null;
        net.sourceforge.plantuml.code.CompressionNone compressionNone4 = new net.sourceforge.plantuml.code.CompressionNone();
        net.sourceforge.plantuml.code.Transcoder transcoder5 = net.sourceforge.plantuml.code.TranscoderImpl.upf9(uRLEncoder2, stringCompressor3, (net.sourceforge.plantuml.code.Compression) compressionNone4);
        net.sourceforge.plantuml.code.CompressionNone compressionNone7 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray12 = compressionNone7.compress(byteArray11);
        byte[] byteArray13 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray12);
        net.sourceforge.plantuml.code.ByteArray byteArray14 = compressionNone4.decompress(byteArray12);
        net.sourceforge.plantuml.code.Transcoder transcoder15 = net.sourceforge.plantuml.code.TranscoderImpl.upf9((net.sourceforge.plantuml.code.URLEncoder) asciiEncoderHex0, (net.sourceforge.plantuml.code.StringCompressor) diagramSourceCompressor1, (net.sourceforge.plantuml.code.Compression) compressionNone4);
        java.lang.String str17 = diagramSourceCompressor1.compress("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        java.lang.String str19 = diagramSourceCompressor1.decompress("");
        java.lang.String str21 = diagramSourceCompressor1.compress("NjRmZg==");
        org.junit.Assert.assertNotNull(transcoder5);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(transcoder15);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str17, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "NjRmZg==" + "'", str21, "NjRmZg==");
    }

    @Test
    public void test898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test898");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = jsonArray7.asString();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a string: [94,94,100,1,-1,0]");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
    }

    @Test
    public void test899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test899");
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler0 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        net.sourceforge.plantuml.json.JsonObject jsonObject1 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject1.add("CLOSE_PAREN_MATH{}", jsonValue3);
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject6.add("CLOSE_PAREN_MATH{}", jsonValue8);
        net.sourceforge.plantuml.json.JsonObject jsonObject10 = jsonObject9.asObject();
        boolean boolean13 = jsonObject9.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject14 = jsonObject1.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject9);
        net.sourceforge.plantuml.json.JsonObject jsonObject17 = jsonObject9.add("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", (long) 97);
        net.sourceforge.plantuml.json.JsonObject jsonObject18 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue20 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject21 = jsonObject18.add("CLOSE_PAREN_MATH{}", jsonValue20);
        net.sourceforge.plantuml.json.JsonObject jsonObject22 = jsonObject17.deepMerge(jsonObject18);
        net.sourceforge.plantuml.json.JsonObject jsonObject25 = jsonObject22.add("[]", "ZP8A");
        defaultHandler0.startObjectName(jsonObject22);
        defaultHandler0.endBoolean(true);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertNotNull(jsonObject10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(jsonObject14);
        org.junit.Assert.assertNotNull(jsonObject17);
        org.junit.Assert.assertNotNull(jsonValue20);
        org.junit.Assert.assertNotNull(jsonObject21);
        org.junit.Assert.assertNotNull(jsonObject22);
        org.junit.Assert.assertNotNull(jsonObject25);
    }

    @Test
    public void test900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test900");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        boolean boolean4 = jsonValue2.isNull();
        boolean boolean5 = jsonValue2.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach7 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue2, codePosition6);
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = executionContextForeach7.getJsonValue();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition9 = executionContextForeach7.getStartForeach();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(executionContextForeach7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNull(codePosition9);
    }

    @Test
    public void test901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test901");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines1 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor4 = blocLines3.iterator();
        boolean boolean5 = uBrexCommandEbnfMultilines1.isCommandForbidden(blocLines3);
        int[] intArray12 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray13 = net.sourceforge.plantuml.json.Json.array(intArray12);
        net.sourceforge.plantuml.utils.BlocLines blocLines15 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines16 = blocLines15.removeEmptyLines();
        java.util.List<java.lang.String> strList17 = blocLines16.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator18 = blocLines16.spliterator();
        boolean boolean19 = jsonArray13.equals((java.lang.Object) blocLines16);
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor20 = blocLines16.iterator();
        java.lang.String str21 = uBrexCommandEbnfMultilines1.explain(blocLines16);
        java.lang.String str22 = uBrexCommandEbnfMultilines0.explain(blocLines16);
        net.sourceforge.plantuml.utils.BlocLines blocLines24 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines25 = blocLines24.removeEmptyLines();
        java.lang.String str26 = uBrexCommandEbnfMultilines0.explain(blocLines24);
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        org.junit.Assert.assertNotNull(blocLines3);
        org.junit.Assert.assertNotNull(stringLocatedItor4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray13);
        org.junit.Assert.assertNotNull(blocLines15);
        org.junit.Assert.assertNotNull(blocLines16);
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(stringLocatedItor20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str21, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str22, "Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertNotNull(blocLines24);
        org.junit.Assert.assertNotNull(blocLines25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "Declaring an EBNF rule with 1 lines" + "'", str26, "Declaring an EBNF rule with 1 lines");
    }

    @Test
    public void test902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test902");
        net.sourceforge.plantuml.tim.builtin.Upper upper0 = new net.sourceforge.plantuml.tim.builtin.Upper();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray9 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = dollar2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = upper0.canCover((int) (byte) 1, (java.util.Set<java.lang.String>) strSet10);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test903");
        net.sourceforge.plantuml.tim.builtin.DateFunction dateFunction0 = new net.sourceforge.plantuml.tim.builtin.DateFunction();
        net.sourceforge.plantuml.tim.builtin.Upper upper2 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray6 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet7 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet7, strArray6);
        boolean boolean9 = upper2.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet7);
        boolean boolean10 = dateFunction0.canCover(1048576, (java.util.Set<java.lang.String>) strSet7);
        java.lang.String[] strArray23 = new java.lang.String[] { "", "cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e", "Empty description", "64ff : 0", "Empty description", "Adding an EBNF documentation comment with 1 lines of text", "<=", "64", "[]", "OPEN_PAREN_MATH{#}", "*" };
        java.util.LinkedHashSet<java.lang.String> strSet24 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet24, strArray23);
        boolean boolean26 = dateFunction0.canCover(0, (java.util.Set<java.lang.String>) strSet24);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "", "cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e", "Empty description", "64ff : 0", "Empty description", "Adding an EBNF documentation comment with 1 lines of text", "<=", "64", "[]", "OPEN_PAREN_MATH{#}", "*" });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test904");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration10 = null;
        net.sourceforge.plantuml.style.Style style11 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet12 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam13 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot14 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, fontConfiguration10, style11, hColorSet12, iSkinParam13);
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore15 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder16 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double17 = eTileOneOrMore15.getH2(stringBounder16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test905");
        net.sourceforge.plantuml.json.Json.DefaultHandler defaultHandler0 = new net.sourceforge.plantuml.json.Json.DefaultHandler();
        int[] intArray7 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = net.sourceforge.plantuml.json.Json.array(intArray7);
        net.sourceforge.plantuml.json.JsonArray jsonArray9 = jsonArray8.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray11 = jsonArray9.add((double) (byte) 1);
        net.sourceforge.plantuml.json.JsonArray jsonArray13 = jsonArray11.add(7);
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.FALSE;
        net.sourceforge.plantuml.json.JsonArray jsonArray15 = jsonArray13.add(jsonValue14);
        defaultHandler0.endArray(jsonArray13);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray9);
        org.junit.Assert.assertNotNull(jsonArray11);
        org.junit.Assert.assertNotNull(jsonArray13);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonArray15);
    }
}
