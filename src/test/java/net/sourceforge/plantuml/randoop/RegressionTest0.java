package net.sourceforge.plantuml.randoop;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test001");
        net.sourceforge.plantuml.real.Real[] realArray0 = new net.sourceforge.plantuml.real.Real[] {};
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList1 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList1, realArray0);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real3 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList1);
            org.junit.Assert.fail("Expected exception of type java.util.NoSuchElementException; message: null");
        } catch (java.util.NoSuchElementException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realArray0);
        org.junit.Assert.assertArrayEquals(realArray0, new net.sourceforge.plantuml.real.Real[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test002");
        java.util.Iterator<net.sourceforge.plantuml.ebnf.Token> tokenItor0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.ShuntingYard shuntingYard1 = new net.sourceforge.plantuml.ebnf.ShuntingYard(tokenItor0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Iterator.hasNext()\" because \"it\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        net.sourceforge.plantuml.utils.ObjectUtils objectUtils0 = new net.sourceforge.plantuml.utils.ObjectUtils();
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterLegacyDefine eaterLegacyDefine1 = new net.sourceforge.plantuml.tim.EaterLegacyDefine(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
        java.io.InputStream inputStream0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.deflate.ByteBitInputStream byteBitInputStream1 = new net.sourceforge.plantuml.code.deflate.ByteBitInputStream(inputStream0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        int int0 = net.sourceforge.plantuml.code.deflate.OutputStreamProtected.MAX_OUTPUT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 1048576 + "'", int0 == 1048576);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        net.sourceforge.plantuml.klimt.geom.XPoint2D xPoint2D0 = null;
        net.sourceforge.plantuml.klimt.geom.XPoint2D xPoint2D1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Direction direction2 = net.sourceforge.plantuml.utils.Direction.fromVector(xPoint2D0, xPoint2D1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.geom.XPoint2D.getX()\" because \"p1\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        net.sourceforge.plantuml.tim.expression.TokenIterator tokenIterator0 = null;
        net.sourceforge.plantuml.tim.expression.Knowledge knowledge1 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.ShuntingYard shuntingYard3 = new net.sourceforge.plantuml.tim.expression.ShuntingYard(tokenIterator0, knowledge1, stringLocated2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TokenIterator.hasMoreTokens()\" because \"it\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
        net.sourceforge.plantuml.real.Real[] realArray0 = new net.sourceforge.plantuml.real.Real[] {};
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real1 = net.sourceforge.plantuml.real.RealUtils.max(realArray0);
            org.junit.Assert.fail("Expected exception of type java.util.NoSuchElementException; message: null");
        } catch (java.util.NoSuchElementException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realArray0);
        org.junit.Assert.assertArrayEquals(realArray0, new net.sourceforge.plantuml.real.Real[] {});
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.REGEX_GROUP;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.REGEX_GROUP + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.REGEX_GROUP));
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterDeclareProcedure eaterDeclareProcedure1 = new net.sourceforge.plantuml.tim.EaterDeclareProcedure(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        net.sourceforge.plantuml.regex.RegexResult regexResult0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Direction direction1 = net.sourceforge.plantuml.utils.Direction.getWBSDirection(regexResult0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.regex.RegexResult.get(String, int)\" because \"arg\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray1 = net.sourceforge.plantuml.json.JsonArray.readFrom("hi!");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.json.ParseException; message: Expected value at 1:1");
        } catch (net.sourceforge.plantuml.json.ParseException e) {
            // Expected exception.
        }
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        net.sourceforge.plantuml.utils.CharsetUtils charsetUtils0 = new net.sourceforge.plantuml.utils.CharsetUtils();
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isExit((java.lang.CharSequence) "CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        net.sourceforge.plantuml.real.Real real0 = null;
        net.sourceforge.plantuml.real.Real[] realArray1 = new net.sourceforge.plantuml.real.Real[] { real0 };
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.real.Real real2 = net.sourceforge.plantuml.real.RealUtils.max(realArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.real.AbstractReal.getLine()\" because the return value of \"java.util.Iterator.next()\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(realArray1);
        org.junit.Assert.assertArrayEquals(realArray1, new net.sourceforge.plantuml.real.Real[] { null });
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.theme.Theme theme3 = eaterTheme2.getTheme();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.nio.PathSystem.getInputFile(String)\" because \"pathSystem\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        net.sourceforge.plantuml.tim.TMode tMode0 = new net.sourceforge.plantuml.tim.TMode();
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterAffectation eaterAffectation1 = new net.sourceforge.plantuml.tim.EaterAffectation(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"sl\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition7 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated8 = null;
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorIf6.jumpToCodePosition(codePosition7, stringLocated8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.jumpToCodePosition(net.sourceforge.plantuml.tim.iterator.CodePosition, net.sourceforge.plantuml.text.StringLocated)\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        net.sourceforge.plantuml.tim.builtin.VariableExists variableExists0 = new net.sourceforge.plantuml.tim.builtin.VariableExists();
        boolean boolean1 = variableExists0.isUnquoted();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_FUNC;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_FUNC + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_FUNC));
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        net.sourceforge.plantuml.preproc.Defines defines0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.builtin.FilenameNoExtension filenameNoExtension1 = new net.sourceforge.plantuml.tim.builtin.FilenameNoExtension(defines0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.Defines.getEnvironmentValue(String)\" because \"defines\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        net.sourceforge.plantuml.utils.Log.perflog("0");
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.DEFINITION;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.DEFINITION + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.DEFINITION));
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration0 = null;
        net.sourceforge.plantuml.style.ISkinSimple iSkinSimple1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.shape.TextBlock textBlock2 = net.sourceforge.plantuml.ebnf.EbnfEngine.syntaxError(fontConfiguration0, iSkinSimple1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.forceFont(net.sourceforge.plantuml.klimt.font.UFont, net.sourceforge.plantuml.klimt.color.HColor)\" because \"fontConfiguration\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        // The following exception was thrown during execution in test generation
        try {
            int int3 = net.sourceforge.plantuml.tim.EaterForeach.size(jsonValue1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        java.lang.String str3 = net.sourceforge.plantuml.utils.I18n.getLocalizedValue("", "hi!", "0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0" + "'", str3, "0");
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines6 = blocLines3.subList(0, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: toIndex = 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        net.sourceforge.plantuml.code.deflate.BitInputStream bitInputStream0 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = net.sourceforge.plantuml.code.deflate.Decompressor.decompress(bitInputStream0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        java.lang.String str0 = net.sourceforge.plantuml.utils.StartUtils.START_PATTERN;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start" + "'", str0, "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        net.sourceforge.plantuml.tim.builtin.DateFunction dateFunction0 = new net.sourceforge.plantuml.tim.builtin.DateFunction();
        boolean boolean1 = dateFunction0.isUnquoted();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf(0);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        // The following exception was thrown during execution in test generation
        try {
            char char3 = eaterTheme2.peekChar();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D0 = null;
        net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D1 = null;
        net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D2 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D3 = net.sourceforge.plantuml.utils.MathUtils.maxDim(xDimension2D0, xDimension2D1, xDimension2D2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.geom.XDimension2D.getWidth()\" because \"dim1\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        net.sourceforge.plantuml.utils.Log.perflog("hi!");
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        net.sourceforge.plantuml.tim.builtin.Dec2hex dec2hex0 = new net.sourceforge.plantuml.tim.builtin.Dec2hex();
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = jsonValue1.asBoolean();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a boolean: 0");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        net.sourceforge.plantuml.regex.Pattern2 pattern2_0 = net.sourceforge.plantuml.utils.StartUtils.patternFilename;
        org.junit.Assert.assertNotNull(pattern2_0);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        net.sourceforge.plantuml.security.SFile sFile0 = null;
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.load(sFile0, lineLocation1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.security.SFile.openBufferedReader()\" because \"f\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        java.io.Reader reader0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.readFrom(reader0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: reader is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        long long4 = jsonValue1.asLong();
        boolean boolean5 = jsonValue1.isArray();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE((double) (byte) 10);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        java.lang.String str0 = net.sourceforge.plantuml.command.PSystemAbstractFactory.EMPTY_DESCRIPTION;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "Empty description" + "'", str0, "Empty description");
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        net.sourceforge.plantuml.tim.builtin.BoolVal boolVal0 = new net.sourceforge.plantuml.tim.builtin.BoolVal();
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value("CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.CONCATENATION;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.CONCATENATION + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.CONCATENATION));
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        net.sourceforge.plantuml.tim.expression.TValue tValue1 = net.sourceforge.plantuml.tim.expression.TValue.fromBoolean(true);
        org.junit.Assert.assertNotNull(tValue1);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterDeclareReturnFunction eaterDeclareReturnFunction1 = new net.sourceforge.plantuml.tim.EaterDeclareReturnFunction(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        double double5 = net.sourceforge.plantuml.utils.MathUtils.min((double) '#', 100.0d, (double) 0, 1.0d, (double) 100);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        net.sourceforge.plantuml.TitledDiagram.FORCE_ELK = true;
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterOption eaterOption1 = new net.sourceforge.plantuml.tim.EaterOption(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = eaterOption1.eatAndGetSpaces();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        java.io.Reader reader0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject1 = net.sourceforge.plantuml.json.JsonObject.readFrom(reader0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: reader is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE_arrow((double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.GROUPING_CLOSE;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.GROUPING_CLOSE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.GROUPING_CLOSE));
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        long long6 = jsonValue3.asLong();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        java.io.Writer writer8 = null;
        net.sourceforge.plantuml.json.PrettyPrint prettyPrint9 = net.sourceforge.plantuml.json.PrettyPrint.indentWithTabs();
        // The following exception was thrown during execution in test generation
        try {
            jsonValue3.writeTo(writer8, (net.sourceforge.plantuml.json.WriterConfig) prettyPrint9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: writer is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertNotNull(prettyPrint9);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isPauseDirective("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic8 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional7.drawU(uGraphic8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        java.lang.String str5 = jsonValue1.toString();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject6 = jsonValue1.asObject();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not an object: 0");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0" + "'", str5, "0");
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue8 = net.sourceforge.plantuml.tim.expression.TValue.fromString(token7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.TitleBox titleBox2 = new net.sourceforge.plantuml.ebnf.TitleBox("0", fontConfiguration1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.add(net.sourceforge.plantuml.klimt.font.FontStyle)\" because \"fc\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.geom.XRectangle2D xRectangle2D10 = eTileOptional7.getInnerPosition((java.lang.CharSequence) "Empty description", stringBounder9);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: member=Empty description class net.sourceforge.plantuml.ebnf.ETileOptional");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createSE((double) 10);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject1 = net.sourceforge.plantuml.json.JsonObject.readFrom("");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.json.ParseException; message: Unexpected end of input at 1:1");
        } catch (net.sourceforge.plantuml.json.ParseException e) {
            // Expected exception.
        }
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIf eaterIf1 = new net.sourceforge.plantuml.tim.EaterIf(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TokenStack tokenStack2 = net.sourceforge.plantuml.tim.expression.TokenStack.eatUntilCloseParenthesisOrComma((net.sourceforge.plantuml.tim.Eater) eaterIf1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        java.io.InputStream inputStream0 = null;
        net.sourceforge.plantuml.utils.LineLocation lineLocation1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.load(inputStream0, lineLocation1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterUndef eaterUndef1 = new net.sourceforge.plantuml.tim.EaterUndef(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        net.sourceforge.plantuml.json.JsonArray jsonArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray1 = net.sourceforge.plantuml.json.JsonArray.unmodifiableArray(jsonArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: array is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterOption eaterOption1 = new net.sourceforge.plantuml.tim.EaterOption(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean4 = tMemoryGlobal3.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal3.variablesNames3();
        // The following exception was thrown during execution in test generation
        try {
            eaterOption1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(trie5);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        java.lang.String str1 = net.sourceforge.plantuml.utils.CharHidder.hide("PFy0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "PFy0" + "'", str1, "PFy0");
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf("Empty description");
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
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
        net.sourceforge.plantuml.tim.TContext tContext17 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal18 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean19 = tMemoryGlobal18.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = null;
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap51 = null;
        // The following exception was thrown during execution in test generation
        try {
            lower0.executeProcedureInternal(tContext17, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal18, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList47, strMap51);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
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
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.LOGICAL_OR;
        org.junit.Assert.assertNotNull(tokenOperator0);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        boolean boolean3 = jsonValue1.isNull();
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue1.cloneMe();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(jsonValue4);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.COMMA;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.COMMA + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.COMMA));
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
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
        net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction codeIteratorReturnFunction17 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction(codeIterator0, tContext7, tMemory8, functionsSet9, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList14);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated18 = codeIteratorReturnFunction17.peek();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.peek()\" because \"this.source\" is null");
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
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        char char1 = 0; // flaky "1) test077(net.sourceforge.plantuml.randoop.RegressionTest0)": net.sourceforge.plantuml.code.AsciiEncoderBase64.encode6bit((byte) -1);
// flaky "1) test077(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertTrue("'" + char1 + "' != '" + '@' + "'", char1 == '@');
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        java.lang.String str0 = net.sourceforge.plantuml.utils.StartUtils.PAUSE_PATTERN;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str0, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        double double3 = net.sourceforge.plantuml.utils.MathUtils.min((double) 0.0f, (double) 1048576, 10.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterOption eaterOption1 = new net.sourceforge.plantuml.tim.EaterOption(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            char char2 = eaterOption1.peekChar();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition1 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile2 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack0, codePosition1);
        boolean boolean3 = executionContextWhile2.isSkipMe();
        org.junit.Assert.assertNotNull(executionContextWhile2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        // The following exception was thrown during execution in test generation
        try {
            java.nio.charset.Charset charset1 = net.sourceforge.plantuml.utils.CharsetUtils.charsetOrDefault("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        net.sourceforge.plantuml.code.CompressionNone compressionNone1 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray6 = compressionNone1.compress(byteArray5);
        byte[] byteArray7 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray6);
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) byteArray7);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf(false);
        // The following exception was thrown during execution in test generation
        try {
            long long2 = jsonValue1.asLong();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a number: false");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        net.sourceforge.plantuml.style.StyleQuery styleQuery0 = net.sourceforge.plantuml.ebnf.ETile.getStyleQuery();
        org.junit.Assert.assertNotNull(styleQuery0);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray7.set((int) (byte) 10, (long) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        double double4 = net.sourceforge.plantuml.utils.MathUtils.max(0.0d, (double) (byte) 0, (double) 100.0f, (double) (-1));
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.NOT;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.NOT + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.NOT));
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        boolean boolean8 = token7.getLeftAssociativity();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue9 = net.sourceforge.plantuml.tim.expression.TValue.fromString(token7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject1 = net.sourceforge.plantuml.json.JsonObject.unmodifiableObject(jsonObject0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean4 = tMemoryGlobal3.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal3.variablesNames3();
        // The following exception was thrown during execution in test generation
        try {
            eaterElseIf1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(trie5);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        net.sourceforge.plantuml.json.PrettyPrint prettyPrint1 = net.sourceforge.plantuml.json.PrettyPrint.indentWithSpaces((int) (byte) 0);
        org.junit.Assert.assertNotNull(prettyPrint1);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore6 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double8 = eTileOneOrMore6.getH1(stringBounder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType2 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token8 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue4);
        net.sourceforge.plantuml.tim.expression.TokenType tokenType10 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token16 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType10, jsonValue12);
        net.sourceforge.plantuml.tim.expression.Token token17 = new net.sourceforge.plantuml.tim.expression.Token('#', tokenType2, jsonValue12);
        net.sourceforge.plantuml.json.JsonValue jsonValue18 = jsonValue12.cloneMe();
        org.junit.Assert.assertTrue("'" + tokenType2 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType2.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + tokenType10 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType10.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(jsonValue18);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        double double5 = net.sourceforge.plantuml.utils.MathUtils.min((double) 100, (double) 0, 100.0d, (double) 10, (double) (-1.0f));
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-1.0d) + "'", double5 == (-1.0d));
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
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
        net.sourceforge.plantuml.tim.expression.Token token22 = tValue11.toToken();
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
        org.junit.Assert.assertNotNull(token22);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        net.sourceforge.plantuml.tim.builtin.GetCurrentTheme getCurrentTheme0 = new net.sourceforge.plantuml.tim.builtin.GetCurrentTheme();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie4 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated5 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper6 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray10 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet11 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet11, strArray10);
        boolean boolean13 = upper6.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet11);
        net.sourceforge.plantuml.tim.TContext tContext14 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal15 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf16 = tMemoryGlobal15.peekIf();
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
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = upper6.executeReturnFunction(tContext14, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal15, stringLocated17, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList44, strMap48);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap50 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue51 = getCurrentTheme0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated5, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList44, strMap50);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.TContext.getThemeMetadata()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(trie4);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(executionContextIf16);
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
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.ADDITION;
        org.junit.Assert.assertNotNull(tokenOperator0);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        double double2 = net.sourceforge.plantuml.utils.MathUtils.min((double) (short) 10, (double) (short) 0);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap18 = null;
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorSub codeIteratorSub21 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorSub((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorIf6, strMap18, tContext19, tMemory20);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.iterator.CodePosition codePosition22 = codeIteratorIf6.getCodePosition();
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
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
        java.io.Reader reader0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray1 = net.sourceforge.plantuml.json.JsonArray.readFrom(reader0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: reader is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value(0.0d);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        net.sourceforge.plantuml.code.Transcoder transcoder0 = net.sourceforge.plantuml.code.TranscoderUtil.getDefaultTranscoderProtected();
        org.junit.Assert.assertNotNull(transcoder0);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.COMMENT_BELOW;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.COMMENT_BELOW + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.COMMENT_BELOW));
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
        net.sourceforge.plantuml.tim.expression.TokenIterator tokenIterator0 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TokenStack.eatUntilCloseParenthesisOrComma(tokenIterator0, stringLocated1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TokenIterator.peekToken()\" because \"it\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
        net.sourceforge.plantuml.code.CompressionHuffman compressionHuffman0 = new net.sourceforge.plantuml.code.CompressionHuffman();
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray2 = compressionHuffman0.decompress(byteArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"buf\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isPauseDirective("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterDumpMemory eaterDumpMemory1 = new net.sourceforge.plantuml.tim.EaterDumpMemory(stringLocated0);
        int int2 = eaterDumpMemory1.getCurrentPosition();
        int int3 = eaterDumpMemory1.getCurrentPosition();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
        byte[] byteArray1 = net.sourceforge.plantuml.code.Upf9Encoder.getBytes("hi!");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 104, (byte) 105, (byte) 33 });
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore6 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D8 = eTileOneOrMore6.calculateDimensionSlow(stringBounder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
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
        // The following exception was thrown during execution in test generation
        try {
            eaterTheme2.analyze(tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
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
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test112");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.ebnf.ETile eTile8 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration9 = null;
        net.sourceforge.plantuml.style.Style style10 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet11 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind13 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile8, fontConfiguration9, style10, hColorSet11, "");
        // The following exception was thrown during execution in test generation
        try {
            eTileLookAheadOrBehind5.push((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind13);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        net.sourceforge.plantuml.json.JsonValue jsonValue0 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        // The following exception was thrown during execution in test generation
        try {
            double double1 = jsonValue0.asDouble();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a number: true");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue0);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        double double5 = net.sourceforge.plantuml.utils.MathUtils.max(10.0d, (double) 1, (double) 1L, (double) 1, (double) (-1.0f));
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        double double3 = net.sourceforge.plantuml.utils.MathUtils.max((double) 100, (double) (short) -1, 100.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator2 = net.sourceforge.plantuml.tim.expression.TokenOperator.getTokenOperator('@', 'a');
        org.junit.Assert.assertNull(tokenOperator2);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL));
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
        net.sourceforge.plantuml.json.JsonValue jsonValue0 = net.sourceforge.plantuml.json.JsonValue.NULL;
        org.junit.Assert.assertNotNull(jsonValue0);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
        net.sourceforge.plantuml.utils.Direction direction0 = net.sourceforge.plantuml.utils.Direction.UP;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + net.sourceforge.plantuml.utils.Direction.UP + "'", direction0.equals(net.sourceforge.plantuml.utils.Direction.UP));
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        net.sourceforge.plantuml.utils.Direction direction0 = net.sourceforge.plantuml.utils.Direction.LEFT;
        net.sourceforge.plantuml.utils.Direction direction1 = direction0.clockwise();
        net.sourceforge.plantuml.utils.Direction direction2 = direction0.getInv();
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + net.sourceforge.plantuml.utils.Direction.LEFT + "'", direction0.equals(net.sourceforge.plantuml.utils.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + direction1 + "' != '" + net.sourceforge.plantuml.utils.Direction.UP + "'", direction1.equals(net.sourceforge.plantuml.utils.Direction.UP));
        org.junit.Assert.assertTrue("'" + direction2 + "' != '" + net.sourceforge.plantuml.utils.Direction.RIGHT + "'", direction2.equals(net.sourceforge.plantuml.utils.Direction.RIGHT));
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
        double double5 = net.sourceforge.plantuml.utils.MathUtils.min((double) 'a', (double) 'a', (double) 10L, (double) 1048576, (double) 0L);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isEndDirective("CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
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
        net.sourceforge.plantuml.tim.expression.TValue tValue13 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue14 = tValue11.equalsOperation(tValue13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TValue.toString()\" because \"v2\" is null");
        } catch (java.lang.NullPointerException e) {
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
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
        net.sourceforge.plantuml.tim.builtin.Lower lower0 = new net.sourceforge.plantuml.tim.builtin.Lower();
        net.sourceforge.plantuml.tim.builtin.Percent percent2 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib4 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower6 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = lower6.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = getStdlib4.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet10);
        boolean boolean14 = percent2.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean15 = lower0.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject1 = net.sourceforge.plantuml.json.JsonObject.readFrom("CLOSE_PAREN_MATH{}");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.json.ParseException; message: Expected value at 1:1");
        } catch (net.sourceforge.plantuml.json.ParseException e) {
            // Expected exception.
        }
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = net.sourceforge.plantuml.json.JsonArray.unmodifiableArray(jsonArray7);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray11 = jsonArray7.set((int) (byte) 10, false);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterInclude eaterInclude1 = new net.sourceforge.plantuml.tim.EaterInclude(stringLocated0);
        java.lang.String str2 = eaterInclude1.getWhat();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.LineLocation lineLocation3 = eaterInclude1.getLineLocation();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getLocation()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        java.io.InputStream inputStream0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getSignatureSha512(inputStream0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.io.InputStream.read()\" because \"is\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test129");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE((double) 100L);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test130");
        net.sourceforge.plantuml.utils.CharHidder charHidder0 = new net.sourceforge.plantuml.utils.CharHidder();
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test131");
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType0 = net.sourceforge.plantuml.tim.TFunctionType.LEGACY_DEFINELONG;
        boolean boolean1 = tFunctionType0.isLegacy();
        org.junit.Assert.assertTrue("'" + tFunctionType0 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.LEGACY_DEFINELONG + "'", tFunctionType0.equals(net.sourceforge.plantuml.tim.TFunctionType.LEGACY_DEFINELONG));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test132");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        trie2.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        trie2.add("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test133");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue8 = net.sourceforge.plantuml.tim.expression.TValue.fromNumber(token7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test134");
        net.sourceforge.plantuml.tim.expression.TValue tValue1 = net.sourceforge.plantuml.tim.expression.TValue.fromInt((int) (byte) 0);
        org.junit.Assert.assertNotNull(tValue1);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test135");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack1 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition2 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile3 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack1, codePosition2);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition4 = executionContextWhile3.getStartWhile();
        tMemoryGlobal0.addWhile(executionContextWhile3);
        org.junit.Assert.assertNotNull(executionContextWhile3);
        org.junit.Assert.assertNull(codePosition4);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test136");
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
        net.sourceforge.plantuml.tim.Trie trie89 = tMemoryGlobal2.variablesNames3();
        java.lang.String str92 = trie89.getLonguestMatchStartingIn("", (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str95 = trie89.getLonguestMatchStartingIn("", 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 1 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNotNull(trie89);
        org.junit.Assert.assertEquals("'" + str92 + "' != '" + "" + "'", str92, "");
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test137");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isUnpauseDirective("\u9eff");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test138");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines4.removeStartingAndEnding("\u9eff", (int) '@');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [0, -62) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test139");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        float float6 = jsonObject0.getFloat("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", (float) (byte) -1);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + (-1.0f) + "'", float6 == (-1.0f));
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test140");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf1 = null;
        int[] intArray8 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray9 = net.sourceforge.plantuml.json.Json.array(intArray8);
        net.sourceforge.plantuml.utils.BlocLines blocLines11 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines12 = blocLines11.removeEmptyLines();
        java.util.List<java.lang.String> strList13 = blocLines12.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator14 = blocLines12.spliterator();
        boolean boolean15 = jsonArray9.equals((java.lang.Object) blocLines12);
        net.sourceforge.plantuml.command.ParserPass parserPass16 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult17 = commandCommentMultilines2_0.execute(pSystemEbnf1, blocLines12, parserPass16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: fromIndex(1) > toIndex(0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray9);
        org.junit.Assert.assertNotNull(blocLines11);
        org.junit.Assert.assertNotNull(blocLines12);
        org.junit.Assert.assertNotNull(strList13);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test141");
        net.sourceforge.plantuml.utils.Log.deletePerfLogFile();
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test142");
        net.sourceforge.plantuml.preproc.Defines defines0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.builtin.Filename filename1 = new net.sourceforge.plantuml.tim.builtin.Filename(defines0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.Defines.getEnvironmentValue(String)\" because \"defines\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test143");
        int int1 = net.sourceforge.plantuml.utils.BlocLines.nbStartingSpace((java.lang.CharSequence) "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test144");
        net.sourceforge.plantuml.utils.Log.perflog("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test145");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated1 = net.sourceforge.plantuml.utils.StartUtils.getPossibleAppend(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getString()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test146");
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap89 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.TMemory tMemory90 = tMemoryGlobal2.forkFromGlobal(strMap89);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Map.size()\" because \"m\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test147");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        net.sourceforge.plantuml.command.MultilinesStrategy multilinesStrategy14 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines15 = blocLines10.cleanList(multilinesStrategy14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.command.MultilinesStrategy.cleanList(java.util.List)\" because \"strategy\" is null");
        } catch (java.lang.NullPointerException e) {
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
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test148");
        java.lang.String str1 = net.sourceforge.plantuml.utils.StartUtils.beforeStartUml("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test149");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray11 = jsonArray7.set((int) (byte) -1, (float) 94);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test150");
        double double2 = net.sourceforge.plantuml.utils.MathUtils.max((double) (byte) 0, (double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 10.0d + "'", double2 == 10.0d);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test151");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIf eaterIf1 = new net.sourceforge.plantuml.tim.EaterIf(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean4 = tMemoryGlobal3.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie5 = tMemoryGlobal3.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack6 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition7 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile8 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack6, codePosition7);
        tMemoryGlobal3.addWhile(executionContextWhile8);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach10 = tMemoryGlobal3.pollForeach();
        // The following exception was thrown during execution in test generation
        try {
            eaterIf1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(executionContextWhile8);
        org.junit.Assert.assertNull(executionContextForeach10);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test152");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.iterator.CodePosition codePosition7 = codeIteratorIf6.getCodePosition();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.getCodePosition()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test153");
        net.sourceforge.plantuml.klimt.geom.XPoint2D xPoint2D0 = null;
        net.sourceforge.plantuml.klimt.geom.XPoint2D xPoint2D1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Direction direction2 = net.sourceforge.plantuml.utils.Direction.leftOrRight(xPoint2D0, xPoint2D1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.geom.XPoint2D.getX()\" because \"p1\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test154");
        net.sourceforge.plantuml.code.CompressionHuffman compressionHuffman0 = new net.sourceforge.plantuml.code.CompressionHuffman();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray7 = net.sourceforge.plantuml.code.ByteArray.from(byteArray3);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray3);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray9 = compressionHuffman0.decompress(byteArray8);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.util.zip.ZipException: incorrect header check");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertNotNull(byteArray8);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test155");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterLegacyDefineLong eaterLegacyDefineLong1 = new net.sourceforge.plantuml.tim.EaterLegacyDefineLong(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test156");
        net.sourceforge.plantuml.utils.CharInspector charInspector0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.EbnfExpression ebnfExpression4 = net.sourceforge.plantuml.ebnf.EbnfExpression.create(charInspector0, false, "PFy0", "0");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.utils.CharInspector.peek(int)\" because \"it\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test157");
        java.time.Month month0 = null;
        java.util.Locale locale1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = net.sourceforge.plantuml.utils.I18nTimeData.monthLong(month0, locale1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Locale.getLanguage()\" because \"locale\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test158");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.EaterAffectationDefine eaterAffectationDefine1 = new net.sourceforge.plantuml.tim.EaterAffectationDefine(stringLocated0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test159");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterDumpMemory eaterDumpMemory1 = new net.sourceforge.plantuml.tim.EaterDumpMemory(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = eaterDumpMemory1.eatAndGetSpaces();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test160");
        net.sourceforge.plantuml.utils.Position position0 = net.sourceforge.plantuml.utils.Position.RIGHT;
        org.junit.Assert.assertTrue("'" + position0 + "' != '" + net.sourceforge.plantuml.utils.Position.RIGHT + "'", position0.equals(net.sourceforge.plantuml.utils.Position.RIGHT));
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test161");
        double double3 = net.sourceforge.plantuml.utils.MathUtils.min((double) 0.0f, 10.0d, (double) 100L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test162");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated15 = blocLines10.getAt(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 10 out of bounds for length 1");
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
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test163");
        net.sourceforge.plantuml.security.SFile sFile0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getSignatureSha512(sFile0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.security.SFile.openFile()\" because \"f\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test164");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decodeLines("");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test165");
        net.sourceforge.plantuml.utils.Log.logStackTrace("CLOSE_PAREN_MATH{}");
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test166");
        net.sourceforge.plantuml.code.CompressionNone compressionNone0 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray5 = compressionNone0.compress(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray7 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray4, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 3 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test167");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.REPETITION_CLOSE;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.REPETITION_CLOSE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.REPETITION_CLOSE));
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test168");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((float) '#');
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray2 = jsonValue1.asArray();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not an array: 35");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test169");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.GREATER_THAN_OR_EQUALS;
        org.junit.Assert.assertNotNull(tokenOperator0);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test170");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor14 = blocLines10.iterator();
        java.lang.Class<?> wildcardClass15 = blocLines10.getClass();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(stringLocatedItor14);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test171");
        net.sourceforge.plantuml.code.CompressionNone compressionNone0 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray5 = compressionNone0.compress(byteArray4);
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray11 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray8, (int) (byte) 0, 1);
        java.lang.String str12 = net.sourceforge.plantuml.utils.SignatureUtils.toString(byteArray8);
        byte[] byteArray13 = compressionNone0.compress(byteArray8);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "PFy0" + "'", str12, "PFy0");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) -1 });
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test172");
        net.sourceforge.plantuml.tim.builtin.IntVal intVal0 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray9 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = dollar2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = intVal0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.builtin.Percent percent15 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib17 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower19 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet23 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet23, strArray22);
        boolean boolean25 = lower19.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet23);
        boolean boolean26 = getStdlib17.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet23);
        boolean boolean27 = percent15.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet23);
        boolean boolean28 = intVal0.canCover((int) (byte) 1, (java.util.Set<java.lang.String>) strSet23);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test173");
        net.sourceforge.plantuml.tim.builtin.RightAlign rightAlign0 = new net.sourceforge.plantuml.tim.builtin.RightAlign();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach4 = null;
        tMemoryGlobal2.addForeach(executionContextForeach4);
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = null;
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue7 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal9 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean10 = tMemoryGlobal9.isEmpty();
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
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = tValue31.dividedBy(tValue37);
        net.sourceforge.plantuml.json.JsonValue jsonValue40 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = jsonValue40.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue40);
        boolean boolean43 = jsonValue40.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue40);
        boolean boolean45 = tValue44.toBoolean();
        boolean boolean46 = tValue44.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = tValue37.equalsOperation(tValue44);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign48 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext49 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory50 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated51 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = jsonValue53.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue53);
        boolean boolean56 = jsonValue53.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue53);
        boolean boolean58 = tValue57.toBoolean();
        boolean boolean59 = tValue57.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue62 = jsonValue61.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue61);
        boolean boolean64 = jsonValue61.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue61);
        net.sourceforge.plantuml.json.JsonValue jsonValue67 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue68 = jsonValue67.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue67);
        boolean boolean70 = jsonValue67.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue67);
        net.sourceforge.plantuml.tim.expression.TValue tValue72 = tValue65.dividedBy(tValue71);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray73 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue57, tValue72 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList74 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean75 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList74, tValueArray73);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap76 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = leftAlign48.executeReturnFunction(tContext49, tMemory50, stringLocated51, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList74, strMap76);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue80 = jsonValue79.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue79);
        boolean boolean82 = jsonValue79.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue79);
        net.sourceforge.plantuml.json.JsonValue jsonValue85 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue86 = jsonValue85.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue85);
        boolean boolean88 = jsonValue85.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue85);
        net.sourceforge.plantuml.tim.expression.TValue tValue90 = tValue83.dividedBy(tValue89);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray91 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue17, tValue25, tValue37, tValue77, tValue90 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList92 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean93 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList92, tValueArray91);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = setVariableValue7.executeReturnFunction(tContext8, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal9, stringLocated11, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList92, strMap94);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap96 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue97 = rightAlign0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated6, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList92, strMap96);
        boolean boolean98 = tValue97.isJson();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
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
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(jsonValue40);
        org.junit.Assert.assertNotNull(jsonValue41);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertNotNull(jsonValue62);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(jsonValue67);
        org.junit.Assert.assertNotNull(jsonValue68);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue72);
        org.junit.Assert.assertNotNull(tValueArray73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertNotNull(jsonValue80);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(jsonValue85);
        org.junit.Assert.assertNotNull(jsonValue86);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue90);
        org.junit.Assert.assertNotNull(tValueArray91);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + true + "'", boolean93 == true);
        org.junit.Assert.assertNotNull(tValue95);
        org.junit.Assert.assertNotNull(tValue97);
        org.junit.Assert.assertTrue("'" + boolean98 + "' != '" + false + "'", boolean98 == false);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test174");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        boolean boolean2 = eaterElseIf1.isTrue();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = eaterElseIf1.eatAndGetNumber();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test175");
        net.sourceforge.plantuml.utils.I18nTimeDataGenerator i18nTimeDataGenerator0 = new net.sourceforge.plantuml.utils.I18nTimeDataGenerator();
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test176");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.ebnf.ETile eTile8 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration9 = null;
        net.sourceforge.plantuml.style.Style style10 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet11 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind13 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile8, fontConfiguration9, style10, hColorSet11, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam14 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional15 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind13, iSkinParam14);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam16 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_17 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind13, iSkinParam16);
        // The following exception was thrown during execution in test generation
        try {
            eTileLookAheadOrBehind5.push((net.sourceforge.plantuml.ebnf.ETile) eTileOptional2_17);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test177");
        char char1 = net.sourceforge.plantuml.code.AsciiEncoderBase64.encode6bit((byte) 10);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'K' + "'", char1 == 'K');
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test178");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack1 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition2 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile3 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack1, codePosition2);
        net.sourceforge.plantuml.tim.expression.Knowledge knowledge4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal5.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie7 = tMemoryGlobal5.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack8 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition9 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile10 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack8, codePosition9);
        tMemoryGlobal5.addWhile(executionContextWhile10);
        net.sourceforge.plantuml.tim.TContext tContext12 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.ReversePolishInterpretor reversePolishInterpretor13 = new net.sourceforge.plantuml.tim.expression.ReversePolishInterpretor(stringLocated0, tokenStack1, knowledge4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5, tContext12);
            org.junit.Assert.fail("Expected exception of type java.util.NoSuchElementException; message: null");
        } catch (java.util.NoSuchElementException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(executionContextWhile3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(executionContextWhile10);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test179");
        char char1 = net.sourceforge.plantuml.code.AsciiEncoder.encode6bit((byte) 0);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '0' + "'", char1 == '0');
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test180");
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap18 = null;
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorSub codeIteratorSub21 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorSub((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorIf6, strMap18, tContext19, tMemory20);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition22 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated23 = null;
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorIf6.jumpToCodePosition(codePosition22, stringLocated23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.jumpToCodePosition(net.sourceforge.plantuml.tim.iterator.CodePosition, net.sourceforge.plantuml.text.StringLocated)\" because \"this.source\" is null");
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
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test181");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf("PFy0");
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test182");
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
        boolean boolean46 = tValue43.isString();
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
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test183");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.removeEmptyLines();
        java.util.List<java.lang.String> strList6 = blocLines5.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.trim();
        net.sourceforge.plantuml.command.CommandControl commandControl9 = uBrexCommandEbnfMultilines0.isValid(blocLines8);
        java.util.Collection<java.lang.String> strCollection10 = uBrexCommandEbnfMultilines0.mandatoryFirstTokensSlow();
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertTrue("'" + commandControl9 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl9.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNull(strCollection10);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test184");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = net.sourceforge.plantuml.json.JsonArray.unmodifiableArray(jsonArray7);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray11 = jsonArray8.set((int) (short) 100, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test185");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.toHexString(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test186");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType2 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token8 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue4);
        net.sourceforge.plantuml.tim.expression.TokenType tokenType10 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token16 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType10, jsonValue12);
        net.sourceforge.plantuml.tim.expression.Token token17 = new net.sourceforge.plantuml.tim.expression.Token('#', tokenType2, jsonValue12);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.Token token18 = token17.muteToFunction();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: null");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType2 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType2.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + tokenType10 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType10.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test187");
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
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder12 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double13 = eTileZeroOrMore11.getWidth(stringBounder12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test188");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decodeLines("PFy0");
        char[] charArray3 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray6 = net.sourceforge.plantuml.utils.Base64Coder.decode(charArray3, 10, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Length of Base64 encoded input string is not a multiple of 4.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 60, (byte) 92, (byte) -76 });
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] {});
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test189");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        long long6 = jsonValue3.asLong();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue8 = token7.getJson();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: null");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test190");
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
            double double9 = eTileOptional7.getWidth(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test191");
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
        boolean boolean22 = tValue21.toBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue23 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue24 = tValue21.logicalAnd(tValue23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TValue.toBoolean()\" because \"v2\" is null");
        } catch (java.lang.NullPointerException e) {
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test192");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor5 = blocLines4.iterator();
        net.sourceforge.plantuml.command.MultilinesStrategy multilinesStrategy6 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines4.cleanList(multilinesStrategy6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.command.MultilinesStrategy.cleanList(java.util.List)\" because \"strategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(stringLocatedItor5);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test193");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        java.lang.String str8 = token7.toString();
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = null;
        net.sourceforge.plantuml.tim.EaterWhile eaterWhile10 = new net.sourceforge.plantuml.tim.EaterWhile(stringLocated9);
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack11 = eaterWhile10.getWhileExpression();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.Token token13 = net.sourceforge.plantuml.tim.expression.TokenType.eatOneToken(token7, (net.sourceforge.plantuml.tim.Eater) eaterWhile10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "CLOSE_PAREN_MATH{}" + "'", str8, "CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertNull(tokenStack11);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test194");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((double) (-1L));
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test195");
        net.sourceforge.plantuml.code.CompressionZlib compressionZlib0 = new net.sourceforge.plantuml.code.CompressionZlib();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray7 = net.sourceforge.plantuml.code.ByteArray.from(byteArray3);
        char[] charArray8 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray9 = compressionZlib0.decompress(byteArray3);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.util.zip.DataFormatException: This canonical code produces an under-full Huffman code tree");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'Z', 'P', '8', '=' });
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test196");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.SPECIAL_SEQUENCE;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.SPECIAL_SEQUENCE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.SPECIAL_SEQUENCE));
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test197");
        java.lang.String str3 = net.sourceforge.plantuml.utils.I18n.getLocalizedValue("2cGA", "[]", "PFy0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "PFy0" + "'", str3, "PFy0");
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test198");
        net.sourceforge.plantuml.tim.builtin.GetAllTheme getAllTheme0 = new net.sourceforge.plantuml.tim.builtin.GetAllTheme();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated3 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper4 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray8 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet9 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet9, strArray8);
        boolean boolean11 = upper4.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet9);
        net.sourceforge.plantuml.tim.TContext tContext12 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal13 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf14 = tMemoryGlobal13.peekIf();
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
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = upper4.executeReturnFunction(tContext12, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal13, stringLocated15, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList42, strMap46);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap48 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue49 = getAllTheme0.executeReturnFunction(tContext1, tMemory2, stringLocated3, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList42, strMap48);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(executionContextIf14);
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
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test199");
        boolean boolean1 = net.sourceforge.plantuml.utils.BlocLines.isSpaceOrTab('#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test200");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        boolean boolean6 = jsonValue1.isFalse();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test201");
        java.io.Reader reader0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.parse(reader0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: reader is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test202");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((double) (byte) -1);
        net.sourceforge.plantuml.tim.expression.TValue tValue2 = new net.sourceforge.plantuml.tim.expression.TValue(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test203");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterDumpMemory eaterDumpMemory1 = new net.sourceforge.plantuml.tim.EaterDumpMemory(stringLocated0);
        int int2 = eaterDumpMemory1.getCurrentPosition();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory4 = null;
        // The following exception was thrown during execution in test generation
        try {
            eaterDumpMemory1.analyze(tContext3, tMemory4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test204");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIncludeDef eaterIncludeDef1 = new net.sourceforge.plantuml.tim.EaterIncludeDef(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator3 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment5 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator3, stringLocatedList4);
        net.sourceforge.plantuml.tim.TContext tContext6 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal7 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie8 = tMemoryGlobal7.variablesNames3();
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet9 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray10 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList11 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList11, stringLocatedArray10);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure codeIteratorProcedure13 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorProcedure((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorShortComment5, tContext6, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7, functionsSet9, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList11);
        // The following exception was thrown during execution in test generation
        try {
            eaterIncludeDef1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie8);
        org.junit.Assert.assertNotNull(stringLocatedArray10);
        org.junit.Assert.assertArrayEquals(stringLocatedArray10, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test205");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getSignatureWithoutImgSrc("[]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "rr5nEOYOVfCnc0DZua69pW00" + "'", str1, "rr5nEOYOVfCnc0DZua69pW00");
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test206");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.GREATER_THAN;
        org.junit.Assert.assertNotNull(tokenOperator0);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test207");
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction0 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower2 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray5 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet6 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet6, strArray5);
        boolean boolean8 = lower2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet6);
        boolean boolean9 = stringFunction0.canCover((int) (byte) 1, (java.util.Set<java.lang.String>) strSet6);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test208");
        net.sourceforge.plantuml.tim.expression.TValue tValue1 = net.sourceforge.plantuml.tim.expression.TValue.fromInt((int) (short) 1);
        net.sourceforge.plantuml.tim.expression.TValue tValue2 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue3 = tValue1.multiply(tValue2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.expression.TValue.isNumber()\" because \"v2\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(tValue1);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test209");
        net.sourceforge.plantuml.ebnf.Symbol symbol1 = net.sourceforge.plantuml.ebnf.Symbol.ALTERNATION;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration2 = null;
        net.sourceforge.plantuml.style.Style style3 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet4 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam5 = null;
        net.sourceforge.plantuml.preproc.ConfigurationStore<net.sourceforge.plantuml.preproc.OptionKey> optionKeyConfigurationStore6 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.ETileBox eTileBox7 = new net.sourceforge.plantuml.ebnf.ETileBox("hi!", symbol1, fontConfiguration2, style3, hColorSet4, iSkinParam5, optionKeyConfigurationStore6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.ConfigurationStore.getValue(Object)\" because \"this.option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + symbol1 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.ALTERNATION + "'", symbol1.equals(net.sourceforge.plantuml.ebnf.Symbol.ALTERNATION));
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test210");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator4 = blocLines2.spliterator();
        net.sourceforge.plantuml.utils.BlocLines blocLines6 = blocLines2.trimSmart((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines9 = blocLines6.removeStartingAndEnding("hi!", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [0, -49) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator4);
        org.junit.Assert.assertNotNull(blocLines6);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test211");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject1 = net.sourceforge.plantuml.json.JsonObject.readFrom("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.json.ParseException; message: Expected value at 1:1");
        } catch (net.sourceforge.plantuml.json.ParseException e) {
            // Expected exception.
        }
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test212");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore6 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore7 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic8 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOneOrMore7.drawU(uGraphic8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test213");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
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
        // The following exception was thrown during execution in test generation
        try {
            eaterElseIf1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal12);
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
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test214");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        java.lang.String str8 = token7.toString();
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = null;
        net.sourceforge.plantuml.tim.EaterIncludeDef eaterIncludeDef10 = new net.sourceforge.plantuml.tim.EaterIncludeDef(stringLocated9);
        java.lang.String str11 = eaterIncludeDef10.getLocation();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.Token token13 = net.sourceforge.plantuml.tim.expression.TokenType.eatOneToken(token7, (net.sourceforge.plantuml.tim.Eater) eaterIncludeDef10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "CLOSE_PAREN_MATH{}" + "'", str8, "CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test215");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack1 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        java.lang.String str2 = tokenStack1.toString();
        java.lang.String str3 = tokenStack1.toString();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        tokenStack1.guessFunctions(stringLocated4);
        net.sourceforge.plantuml.tim.expression.Knowledge knowledge6 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory7 = null;
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.ReversePolishInterpretor reversePolishInterpretor9 = new net.sourceforge.plantuml.tim.expression.ReversePolishInterpretor(stringLocated0, tokenStack1, knowledge6, tMemory7, tContext8);
            org.junit.Assert.fail("Expected exception of type java.util.NoSuchElementException; message: null");
        } catch (java.util.NoSuchElementException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test216");
        net.sourceforge.plantuml.code.Tokens tokens0 = new net.sourceforge.plantuml.code.Tokens();
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test217");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isStartDirective("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test218");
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
            double double9 = eTileLookAheadOrBehind5.getH2(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test219");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = tMemoryGlobal0.peekIf();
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
        net.sourceforge.plantuml.tim.TVariableScope tVariableScope92 = net.sourceforge.plantuml.tim.TVariableScope.LOCAL;
        net.sourceforge.plantuml.text.StringLocated stringLocated93 = null;
        // The following exception was thrown during execution in test generation
        try {
            tMemoryGlobal0.putVariable("2cGA", tValue91, tVariableScope92, stringLocated93);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(executionContextIf1);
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
        org.junit.Assert.assertTrue("'" + tVariableScope92 + "' != '" + net.sourceforge.plantuml.tim.TVariableScope.LOCAL + "'", tVariableScope92.equals(net.sourceforge.plantuml.tim.TVariableScope.LOCAL));
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test220");
        net.sourceforge.plantuml.tim.expression.Expression expression0 = new net.sourceforge.plantuml.tim.expression.Expression();
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test221");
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap18 = null;
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorSub codeIteratorSub21 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorSub((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorIf6, strMap18, tContext19, tMemory20);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap22 = codeIteratorSub21.getSubs();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Map.getClass()\" because \"m\" is null");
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
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test222");
        net.sourceforge.plantuml.tim.TFunctionType tFunctionType0 = net.sourceforge.plantuml.tim.TFunctionType.LEGACY_DEFINE;
        org.junit.Assert.assertTrue("'" + tFunctionType0 + "' != '" + net.sourceforge.plantuml.tim.TFunctionType.LEGACY_DEFINE + "'", tFunctionType0.equals(net.sourceforge.plantuml.tim.TFunctionType.LEGACY_DEFINE));
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test223");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.REPETITION_SYMBOL;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.REPETITION_SYMBOL + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.REPETITION_SYMBOL));
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test224");
        net.sourceforge.plantuml.json.JsonArray jsonArray0 = net.sourceforge.plantuml.json.Json.array();
        org.junit.Assert.assertNotNull(jsonArray0);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test225");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterInclude eaterInclude1 = new net.sourceforge.plantuml.tim.EaterInclude(stringLocated0);
        java.lang.String str2 = eaterInclude1.getWhat();
        // The following exception was thrown during execution in test generation
        try {
            char char3 = eaterInclude1.peekChar();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test226");
        net.sourceforge.plantuml.code.TranscoderSmart transcoderSmart0 = new net.sourceforge.plantuml.code.TranscoderSmart();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = transcoderSmart0.decode("2cGA");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: net.sourceforge.plantuml.code.NoPlantumlCompressionException: java.util.zip.ZipException: incorrect header check");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test227");
        net.sourceforge.plantuml.ebnf.ETileEmpty eTileEmpty0 = new net.sourceforge.plantuml.ebnf.ETileEmpty();
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation1 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam2 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional3 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation1, iSkinParam2);
        // The following exception was thrown during execution in test generation
        try {
            eTileEmpty0.push((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation1);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test228");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie1 = tMemoryGlobal0.variablesNames3();
        trie1.add("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNotNull(trie1);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test229");
        net.sourceforge.plantuml.json.JsonValue jsonValue0 = net.sourceforge.plantuml.json.Json.TRUE;
        org.junit.Assert.assertNotNull(jsonValue0);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test230");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue1);
        boolean boolean4 = jsonValue1.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue1);
        boolean boolean6 = tValue5.toBoolean();
        net.sourceforge.plantuml.json.JsonValue jsonValue8 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue9 = jsonValue8.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue8);
        boolean boolean11 = jsonValue8.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue12 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue8);
        boolean boolean13 = tValue12.toBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue14 = tValue5.notEquals(tValue12);
        int int15 = tValue5.toInt();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertNotNull(jsonValue9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(tValue14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test231");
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
            net.sourceforge.plantuml.klimt.geom.XDimension2D xDimension2D9 = eTileLookAheadOrBehind5.calculateDimensionSlow(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test232");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        real2.printCreationStackTrace();
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test233");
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap18 = null;
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorSub codeIteratorSub21 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorSub((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorIf6, strMap18, tContext19, tMemory20);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.iterator.CodePosition codePosition22 = codeIteratorSub21.getCodePosition();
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
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test234");
        net.sourceforge.plantuml.tim.builtin.HslColor hslColor0 = new net.sourceforge.plantuml.tim.builtin.HslColor();
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test235");
        double double3 = net.sourceforge.plantuml.utils.MathUtils.min((double) (short) 0, (double) (-1), (double) 97);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-1.0d) + "'", double3 == (-1.0d));
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test236");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.SPACES;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.SPACES + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.SPACES));
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test237");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray6 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        net.sourceforge.plantuml.code.ByteArray byteArray7 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertNotNull(byteArray7);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test238");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.REPETITION_MINUS_CLOSE;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.REPETITION_MINUS_CLOSE + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.REPETITION_MINUS_CLOSE));
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test239");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decode("rr5nEOYOVfCnc0DZua69pW00");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -82, (byte) -66, (byte) 103, (byte) 16, (byte) -26, (byte) 14, (byte) 85, (byte) -16, (byte) -89, (byte) 115, (byte) 64, (byte) -39, (byte) -71, (byte) -82, (byte) -67, (byte) -91, (byte) 109, (byte) 52 });
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test240");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder10 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double11 = eTileLookAheadOrBehind5.getWidth(stringBounder10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test241");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value(100L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = jsonValue1.asString();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a string: 100");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test242");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        java.lang.String str6 = net.sourceforge.plantuml.utils.SignatureUtils.toString(byteArray2);
        char[] charArray8 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (short) -1);
        java.lang.String str10 = net.sourceforge.plantuml.code.Upf9Decoder.decodeString(byteArray2, (int) 'K');
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "PFy0" + "'", str6, "PFy0");
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] {});
// flaky "2) test242(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\u9eff" + "'", str10, "\u9eff");
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test243");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(true);
        boolean boolean2 = executionContextIf1.hasBeenBurn();
        org.junit.Assert.assertNotNull(executionContextIf1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test244");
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
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = tValue37.toJson();
        boolean boolean39 = tValue37.toBoolean();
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
        org.junit.Assert.assertNull(jsonValue38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test245");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray8.add((double) (byte) 1);
        int int11 = jsonArray10.size();
        java.util.List<net.sourceforge.plantuml.json.JsonValue> jsonValueList12 = jsonArray10.values();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue14 = jsonArray10.get((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 100 out of bounds for length 7");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 7 + "'", int11 == 7);
        org.junit.Assert.assertNotNull(jsonValueList12);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test246");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic10 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileLookAheadOrBehind5.drawU(uGraphic10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test247");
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
        java.lang.String str73 = tValue72.toString();
        boolean boolean74 = tValue72.isString();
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
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "0" + "'", str73, "0");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test248");
        net.sourceforge.plantuml.tim.TVariableScope tVariableScope1 = net.sourceforge.plantuml.tim.TVariableScope.lazzyParse("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertNull(tVariableScope1);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test249");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE_arrow((double) 1048576);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test250");
        double double2 = net.sourceforge.plantuml.utils.MathUtils.min((double) (-1.0f), (double) 100L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-1.0d) + "'", double2 == (-1.0d));
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test251");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonObject jsonObject2 = jsonValue1.asObject();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not an object: 0");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test252");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = jsonValue1.cloneMe();
        boolean boolean3 = jsonValue1.isNull();
        boolean boolean4 = jsonValue1.isString();
        int int5 = jsonValue1.asInt();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray6 = jsonValue1.asArray();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not an array: 0");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test253");
        int int1 = net.sourceforge.plantuml.utils.BlocLines.nbStartingSpace((java.lang.CharSequence) "CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test254");
        net.sourceforge.plantuml.tim.TContext tContext0 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory1 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = null;
        net.sourceforge.plantuml.tim.VariableManager variableManager3 = new net.sourceforge.plantuml.tim.VariableManager(tContext0, tMemory1, stringLocated2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = variableManager3.getVarnameAt("Declaring an EBNF rule with 1 lines", (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 47 out of bounds for length 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test255");
        java.lang.String str1 = net.sourceforge.plantuml.utils.CharHidder.unhide("Empty description");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "Empty description" + "'", str1, "Empty description");
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test256");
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
        uBrexCommandEbnfMultilines0.getPatternEndToto();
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
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test257");
        net.sourceforge.plantuml.ebnf.UBrexCommandComment uBrexCommandComment0 = new net.sourceforge.plantuml.ebnf.UBrexCommandComment();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.addString("CLOSE_PAREN_MATH{}");
        net.sourceforge.plantuml.command.CommandControl commandControl5 = uBrexCommandComment0.isValid(blocLines4);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertTrue("'" + commandControl5 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl5.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test258");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decodeLines("PFy0\n");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 60, (byte) 92, (byte) -76 });
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test259");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = net.sourceforge.plantuml.utils.BlocLines.from((java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        java.lang.String str8 = blocLines7.toString();
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test260");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf(1.0d);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test261");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray6 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        char[] charArray7 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2);
        java.lang.String str8 = net.sourceforge.plantuml.utils.Base64Coder.encodeLines(byteArray2);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'Z', 'P', '8', '=' });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ZP8=\n" + "'", str8, "ZP8=\n");
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test262");
        byte[] byteArray1 = net.sourceforge.plantuml.code.Upf9Encoder.getBytes("2cGA");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 50, (byte) 99, (byte) 71, (byte) 65 });
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test263");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double7 = eTileLookAheadOrBehind5.getH2(stringBounder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test264");
        net.sourceforge.plantuml.preproc.Defines defines0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.builtin.Dirpath dirpath1 = new net.sourceforge.plantuml.tim.builtin.Dirpath(defines0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.preproc.Defines.getEnvironmentValue(String)\" because \"defines\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test265");
        java.lang.String str1 = net.sourceforge.plantuml.utils.SignatureUtils.getMD5Hex("Declaring an EBNF rule with 1 lines");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "85e9d13c615f3114b3e467a327c15cf6" + "'", str1, "85e9d13c615f3114b3e467a327c15cf6");
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test266");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double7 = eTileLookAheadOrBehind5.getWidth(stringBounder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test267");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.AFFECTATION;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.AFFECTATION + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.AFFECTATION));
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test268");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.NUMBER;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.NUMBER + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.NUMBER));
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test269");
        java.util.function.Supplier<java.lang.String> strSupplier0 = null;
        net.sourceforge.plantuml.utils.Log.info(strSupplier0);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test270");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterOption eaterOption1 = new net.sourceforge.plantuml.tim.EaterOption(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie4 = tMemoryGlobal3.variablesNames3();
        tMemoryGlobal3.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        // The following exception was thrown during execution in test generation
        try {
            eaterOption1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie4);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test271");
        net.sourceforge.plantuml.tim.TrieImpl trieImpl0 = new net.sourceforge.plantuml.tim.TrieImpl();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = trieImpl0.getLonguestMatchStartingIn("85e9d13c615f3114b3e467a327c15cf6", 94);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 94 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test272");
        net.sourceforge.plantuml.TitledDiagram.FORCE_ELK = false;
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test273");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL_OPEN;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL_OPEN + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.OPTIONAL_OPEN));
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test274");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip0 = new net.sourceforge.plantuml.code.CompressionGZip();
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray2 = compressionGZip0.decompress(byteArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"buf\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test275");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.removeEmptyLines();
        java.util.List<java.lang.String> strList6 = blocLines5.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.trim();
        net.sourceforge.plantuml.command.CommandControl commandControl9 = uBrexCommandEbnfMultilines0.isValid(blocLines8);
        net.sourceforge.plantuml.utils.BlocLines blocLines11 = blocLines8.addString("[]");
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertTrue("'" + commandControl9 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl9.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(blocLines11);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test276");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip0 = new net.sourceforge.plantuml.code.CompressionGZip();
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 0, (byte) 10, (byte) 0 };
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray7 = compressionGZip0.compress(byteArray6);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 0, (byte) 10, (byte) 0 });
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test277");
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
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder12 = null;
        double double13 = eTileZeroOrMore11.getH1(stringBounder12);
        org.junit.Assert.assertTrue("'" + double13 + "' != '" + 10.0d + "'", double13 == 10.0d);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test278");
        net.sourceforge.plantuml.code.CompressionGZip compressionGZip0 = new net.sourceforge.plantuml.code.CompressionGZip();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        java.lang.String str7 = net.sourceforge.plantuml.utils.SignatureUtils.toString(byteArray3);
        char[] charArray9 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray10 = compressionGZip0.compress(byteArray3);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "PFy0" + "'", str7, "PFy0");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] {});
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test279");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType2 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token8 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue4);
        net.sourceforge.plantuml.tim.expression.TokenType tokenType10 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token16 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType10, jsonValue12);
        net.sourceforge.plantuml.tim.expression.Token token17 = new net.sourceforge.plantuml.tim.expression.Token('#', tokenType2, jsonValue12);
        java.lang.String str18 = token17.getSurface();
        org.junit.Assert.assertTrue("'" + tokenType2 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType2.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + tokenType10 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType10.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "#" + "'", str18, "#");
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test280");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.DIVISION;
        org.junit.Assert.assertNotNull(tokenOperator0);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test281");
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
        net.sourceforge.plantuml.ebnf.ETile eTile17 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileNot15.push(eTile17);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test282");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterReturn eaterReturn1 = new net.sourceforge.plantuml.tim.EaterReturn(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean2 = eaterReturn1.matchAffectation();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getString()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test283");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType2 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token8 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue4);
        net.sourceforge.plantuml.json.JsonValue jsonValue10 = net.sourceforge.plantuml.json.JsonValue.valueOf(10);
        net.sourceforge.plantuml.tim.expression.Token token11 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue10);
        org.junit.Assert.assertTrue("'" + tokenType2 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType2.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(jsonValue10);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test284");
        net.sourceforge.plantuml.tim.StringEater stringEater1 = new net.sourceforge.plantuml.tim.StringEater("CLOSE_PAREN_MATH{}");
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test285");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        boolean boolean7 = jsonObject3.getBoolean("Empty description", false);
        java.lang.String str10 = jsonObject3.getString("hi!", "Empty description");
        net.sourceforge.plantuml.json.JsonObject jsonObject11 = new net.sourceforge.plantuml.json.JsonObject(jsonObject3);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Empty description" + "'", str10, "Empty description");
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test286");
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
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = jsonValue28.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue28);
        boolean boolean31 = jsonValue28.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue28);
        net.sourceforge.plantuml.tim.expression.TValue tValue33 = tValue22.logicalOr(tValue32);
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
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(tValue33);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test287");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore1 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder2 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double3 = eTileOneOrMore1.getH2(stringBounder2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test288");
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = jsonValue2.cloneMe();
        boolean boolean4 = jsonValue2.isNull();
        boolean boolean5 = jsonValue2.isString();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach7 = net.sourceforge.plantuml.tim.ExecutionContextForeach.fromValue("[]", jsonValue2, codePosition6);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue8 = executionContextForeach7.currentValue();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: null");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(executionContextForeach7);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test289");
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
        tMemoryGlobal2.dumpDebug("[]");
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach39 = tMemoryGlobal2.peekForeach();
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
        org.junit.Assert.assertNull(executionContextForeach39);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test290");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.tim.EaterTheme eaterTheme2 = new net.sourceforge.plantuml.tim.EaterTheme(stringLocated0, pathSystem1);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.LineLocation lineLocation3 = eaterTheme2.getLineLocation();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getLocation()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test291");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray9 = jsonArray7.add(true);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray12 = jsonArray9.set(94, (float) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 94 out of bounds for length 7");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray9);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test292");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        java.util.Collection<java.lang.String> strCollection2 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        net.sourceforge.plantuml.regex.Pattern2 pattern2_3 = commandCommentMultilines2_0.getEndPattern();
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(pattern2_3);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test293");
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
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorShortComment2.next();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.next()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(stringLocatedArray7);
        org.junit.Assert.assertArrayEquals(stringLocatedArray7, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test294");
        java.lang.String str1 = net.sourceforge.plantuml.utils.CharHidder.hide("Empty description");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "Empty description" + "'", str1, "Empty description");
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test295");
        net.sourceforge.plantuml.code.TranscoderSmart transcoderSmart0 = new net.sourceforge.plantuml.code.TranscoderSmart();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = transcoderSmart0.decode("85e9d13c615f3114b3e467a327c15cf6");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: net.sourceforge.plantuml.code.NoPlantumlCompressionException: java.util.zip.ZipException: incorrect header check");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test296");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment2 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator0, stringLocatedList1);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated3 = codeIteratorShortComment2.peek();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.peek()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test297");
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey0 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.tim.builtin.Substr substr5 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent7 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib9 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower11 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet15 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet15, strArray14);
        boolean boolean17 = lower11.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet15);
        boolean boolean18 = getStdlib9.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet15);
        boolean boolean19 = percent7.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet15);
        boolean boolean20 = substr5.canCover(0, (java.util.Set<java.lang.String>) strSet15);
        net.sourceforge.plantuml.tim.TContext tContext21 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal22 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean23 = tMemoryGlobal22.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie24 = tMemoryGlobal22.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated25 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature26 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext27 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal28 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean29 = tMemoryGlobal28.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie30 = tMemoryGlobal28.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack31 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition32 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile33 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack31, codePosition32);
        tMemoryGlobal28.addWhile(executionContextWhile33);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach35 = tMemoryGlobal28.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated36 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline37 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext38 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal39 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean40 = tMemoryGlobal39.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated41 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign42 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext43 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory44 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated45 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue47 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue48 = jsonValue47.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue47);
        boolean boolean50 = jsonValue47.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue51 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue47);
        boolean boolean52 = tValue51.toBoolean();
        boolean boolean53 = tValue51.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue55 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue56 = jsonValue55.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue55);
        boolean boolean58 = jsonValue55.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue59 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue55);
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue62 = jsonValue61.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue61);
        boolean boolean64 = jsonValue61.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue61);
        net.sourceforge.plantuml.tim.expression.TValue tValue66 = tValue59.dividedBy(tValue65);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray67 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue51, tValue66 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList68 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean69 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList68, tValueArray67);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap70 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = leftAlign42.executeReturnFunction(tContext43, tMemory44, stringLocated45, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList68, strMap70);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap72 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue73 = breakline37.executeReturnFunction(tContext38, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal39, stringLocated41, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList68, strMap72);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap74 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue75 = feature26.executeReturnFunction(tContext27, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal28, stringLocated36, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList68, strMap74);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap76 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = substr5.executeReturnFunction(tContext21, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal22, stringLocated25, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList68, strMap76);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap78 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue79 = getJsonKey0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated4, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList68, strMap78);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(trie24);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(trie30);
        org.junit.Assert.assertNotNull(executionContextWhile33);
        org.junit.Assert.assertNull(executionContextForeach35);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(jsonValue47);
        org.junit.Assert.assertNotNull(jsonValue48);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(tValue51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(jsonValue55);
        org.junit.Assert.assertNotNull(jsonValue56);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(tValue59);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertNotNull(jsonValue62);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(tValue66);
        org.junit.Assert.assertNotNull(tValueArray67);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue73);
        org.junit.Assert.assertNotNull(tValue75);
        org.junit.Assert.assertNotNull(tValue77);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test298");
        net.sourceforge.plantuml.code.CompressionZlib compressionZlib0 = new net.sourceforge.plantuml.code.CompressionZlib();
        net.sourceforge.plantuml.code.CompressionNone compressionNone2 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray7 = compressionNone2.compress(byteArray6);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray9 = compressionZlib0.decompress(byteArray8);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.util.zip.DataFormatException: Reserved block type");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test299");
        java.lang.String str1 = net.sourceforge.plantuml.utils.CharHidder.unhide("rr5nEOYOVfCnc0DZua69pW00");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "rr5nEOYOVfCnc0DZua69pW00" + "'", str1, "rr5nEOYOVfCnc0DZua69pW00");
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test300");
        net.sourceforge.plantuml.code.AsciiEncoderHex asciiEncoderHex0 = new net.sourceforge.plantuml.code.AsciiEncoderHex();
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = asciiEncoderHex0.decode("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: For input string: \"((\" under radix 16");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test301");
        net.sourceforge.plantuml.utils.Log.logStackTrace("Empty description");
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test302");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines6 = blocLines2.removeFewChars(0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: fromIndex(1) > toIndex(0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test303");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = net.sourceforge.plantuml.json.Json.object();
        org.junit.Assert.assertNotNull(jsonObject0);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test304");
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
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic10 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileNot7.drawU(uGraphic10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test305");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decodeLines("PFy0");
        java.lang.String str2 = net.sourceforge.plantuml.utils.Base64Coder.encodeLines(byteArray1);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray1, (int) (byte) 100, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 60, (byte) 92, (byte) -76 });
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "PFy0\n" + "'", str2, "PFy0\n");
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test306");
        double double2 = net.sourceforge.plantuml.utils.MathUtils.max((double) '#', (double) 'a');
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 97.0d + "'", double2 == 97.0d);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test307");
        net.sourceforge.plantuml.tim.builtin.LoadJson loadJson0 = new net.sourceforge.plantuml.tim.builtin.LoadJson();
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
        net.sourceforge.plantuml.text.StringLocated stringLocated46 = null;
        java.util.List<net.sourceforge.plantuml.tim.expression.TValue> tValueList47 = null;
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap48 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue49 = loadJson0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal11, stringLocated46, tValueList47, strMap48);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.List.get(int)\" because \"values\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test308");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray8.add((double) (byte) 1);
        net.sourceforge.plantuml.json.JsonArray jsonArray12 = jsonArray8.add(10);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertNotNull(jsonArray12);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test309");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isStartDirective("Empty description");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test310");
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
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = asciiEncoderHex0.decode("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: For input string: \"((\" under radix 16");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(transcoder5);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(transcoder15);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test311");
        int int1 = net.sourceforge.plantuml.utils.BlocLines.nbStartingSpace((java.lang.CharSequence) "rr5nEOYOVfCnc0DZua69pW00");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test312");
        net.sourceforge.plantuml.ebnf.PSystemEbnfFactory pSystemEbnfFactory0 = new net.sourceforge.plantuml.ebnf.PSystemEbnfFactory();
        net.sourceforge.plantuml.nio.PathSystem pathSystem1 = null;
        net.sourceforge.plantuml.core.UmlSource umlSource2 = null;
        net.sourceforge.plantuml.Previous previous3 = null;
        net.sourceforge.plantuml.preproc.PreprocessingArtifact preprocessingArtifact4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.List<net.sourceforge.plantuml.explain.Explanation> explanationList5 = pSystemEbnfFactory0.explain(pathSystem1, umlSource2, previous3, preprocessingArtifact4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test313");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.removeEmptyLines();
        java.util.List<java.lang.String> strList6 = blocLines5.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.trim();
        net.sourceforge.plantuml.command.CommandControl commandControl9 = uBrexCommandEbnfMultilines0.isValid(blocLines8);
        boolean boolean10 = uBrexCommandEbnfMultilines0.syntaxWithFinalBracket();
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertTrue("'" + commandControl9 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl9.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test314");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value(false);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test315");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        double double3 = realOrigin0.getCurrentValue();
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test316");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject5 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject8 = jsonObject5.add("CLOSE_PAREN_MATH{}", jsonValue7);
        net.sourceforge.plantuml.json.JsonObject jsonObject9 = jsonObject8.asObject();
        boolean boolean12 = jsonObject8.getBoolean("Empty description", false);
        net.sourceforge.plantuml.json.JsonObject jsonObject13 = jsonObject0.set("PFy0", (net.sourceforge.plantuml.json.JsonValue) jsonObject8);
        boolean boolean14 = jsonObject8.isEmpty();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonObject8);
        org.junit.Assert.assertNotNull(jsonObject9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(jsonObject13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test317");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        long long6 = jsonValue3.asLong();
        net.sourceforge.plantuml.tim.expression.Token token7 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType1, jsonValue3);
        java.lang.String str8 = token7.getSurface();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.Token token9 = token7.muteToFunction();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: null");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test318");
        double double4 = net.sourceforge.plantuml.utils.MathUtils.min((double) 100, (double) 'a', (double) '#', (double) (byte) 1);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 1.0d + "'", double4 == 1.0d);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test319");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.Trie trie1 = tMemoryGlobal0.variablesNames3();
        tMemoryGlobal0.removeVariable("rr5nEOYOVfCnc0DZua69pW00");
        net.sourceforge.plantuml.tim.expression.TValue tValue5 = tMemoryGlobal0.getVariable("85e9d13c615f3114b3e467a327c15cf6");
        org.junit.Assert.assertNotNull(trie1);
        org.junit.Assert.assertNull(tValue5);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test320");
        net.sourceforge.plantuml.real.RealUtils realUtils0 = new net.sourceforge.plantuml.real.RealUtils();
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test321");
        net.sourceforge.plantuml.code.deflate.BitInputStream bitInputStream0 = null;
        net.sourceforge.plantuml.code.deflate.OutputStreamProtected outputStreamProtected1 = new net.sourceforge.plantuml.code.deflate.OutputStreamProtected();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.deflate.Decompressor.decompress(bitInputStream0, outputStreamProtected1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test322");
        int int1 = net.sourceforge.plantuml.code.AsciiEncoder.decode6bit('@');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test323");
        net.sourceforge.plantuml.real.RealOrigin realOrigin0 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real2 = realOrigin0.addAtLeast(0.0d);
        double double3 = realOrigin0.getCurrentValue();
        net.sourceforge.plantuml.real.RealOrigin realOrigin4 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real6 = realOrigin4.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.RealOrigin realOrigin7 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real9 = realOrigin7.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray10 = new net.sourceforge.plantuml.real.Real[] { realOrigin7 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList11 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList11, realArray10);
        net.sourceforge.plantuml.real.Real real13 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList11);
        net.sourceforge.plantuml.real.Real real15 = real13.addFixed((double) 10L);
        net.sourceforge.plantuml.real.RealOrigin realOrigin16 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real18 = realOrigin16.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray19 = new net.sourceforge.plantuml.real.Real[] { realOrigin16 };
        java.util.ArrayList<net.sourceforge.plantuml.real.Real> realList20 = new java.util.ArrayList<net.sourceforge.plantuml.real.Real>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList20, realArray19);
        net.sourceforge.plantuml.real.Real real22 = net.sourceforge.plantuml.real.RealUtils.max((java.util.Collection<net.sourceforge.plantuml.real.Real>) realList20);
        net.sourceforge.plantuml.real.RealOrigin realOrigin23 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.RealOrigin realOrigin24 = net.sourceforge.plantuml.real.RealUtils.createOrigin();
        net.sourceforge.plantuml.real.Real real26 = realOrigin24.addAtLeast(0.0d);
        net.sourceforge.plantuml.real.Real[] realArray27 = new net.sourceforge.plantuml.real.Real[] { realOrigin0, realOrigin4, real13, real22, realOrigin23, realOrigin24 };
        net.sourceforge.plantuml.real.Real real28 = net.sourceforge.plantuml.real.RealUtils.min(realArray27);
        org.junit.Assert.assertNotNull(realOrigin0);
        org.junit.Assert.assertNotNull(real2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertNotNull(realOrigin4);
        org.junit.Assert.assertNotNull(real6);
        org.junit.Assert.assertNotNull(realOrigin7);
        org.junit.Assert.assertNotNull(real9);
        org.junit.Assert.assertNotNull(realArray10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(real13);
        org.junit.Assert.assertNotNull(real15);
        org.junit.Assert.assertNotNull(realOrigin16);
        org.junit.Assert.assertNotNull(real18);
        org.junit.Assert.assertNotNull(realArray19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(real22);
        org.junit.Assert.assertNotNull(realOrigin23);
        org.junit.Assert.assertNotNull(realOrigin24);
        org.junit.Assert.assertNotNull(real26);
        org.junit.Assert.assertNotNull(realArray27);
        org.junit.Assert.assertNotNull(real28);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test324");
        net.sourceforge.plantuml.utils.I18n i18n0 = new net.sourceforge.plantuml.utils.I18n();
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test325");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam8 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_9 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam8);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic10 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional2_9.drawU(uGraphic10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test326");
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
        // The following exception was thrown during execution in test generation
        try {
            double double18 = eTileConcatenation0.getWidth(stringBounder17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.font\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test327");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decodeLines("PFy0");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = net.sourceforge.plantuml.utils.Base64Coder.encodeLines(byteArray1, 0, 97, (int) '@', "PFy0");
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 3 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 60, (byte) 92, (byte) -76 });
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test328");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        boolean boolean1 = commandCommentMultilines2_0.syntaxWithFinalBracket();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test329");
        net.sourceforge.plantuml.json.JsonValue jsonValue0 = net.sourceforge.plantuml.json.Json.FALSE;
        org.junit.Assert.assertNotNull(jsonValue0);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test330");
        java.time.Month month0 = null;
        java.util.Locale locale1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = net.sourceforge.plantuml.utils.I18nTimeData.monthShort(month0, locale1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Locale.getLanguage()\" because \"locale\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test331");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        boolean boolean7 = jsonObject3.getBoolean("Empty description", false);
        java.lang.String str10 = jsonObject3.getString("hi!", "Empty description");
        // The following exception was thrown during execution in test generation
        try {
            int int11 = jsonObject3.asInt();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a number: {\"CLOSE_PAREN_MATH{}\":true}");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Empty description" + "'", str10, "Empty description");
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test332");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean1 = tMemoryGlobal0.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie2 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.Trie trie3 = tMemoryGlobal0.variablesNames3();
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile4 = tMemoryGlobal0.pollWhile();
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue6 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext7 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal8 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean9 = tMemoryGlobal8.isEmpty();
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
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = jsonValue32.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue32);
        boolean boolean35 = jsonValue32.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue32);
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = tValue30.dividedBy(tValue36);
        net.sourceforge.plantuml.json.JsonValue jsonValue39 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue40 = jsonValue39.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue39);
        boolean boolean42 = jsonValue39.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue39);
        boolean boolean44 = tValue43.toBoolean();
        boolean boolean45 = tValue43.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = tValue36.equalsOperation(tValue43);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign47 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext48 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory49 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated50 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue52 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = jsonValue52.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue52);
        boolean boolean55 = jsonValue52.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue56 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue52);
        boolean boolean57 = tValue56.toBoolean();
        boolean boolean58 = tValue56.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = jsonValue60.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue60);
        boolean boolean63 = jsonValue60.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue64 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue60);
        net.sourceforge.plantuml.json.JsonValue jsonValue66 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue67 = jsonValue66.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue66);
        boolean boolean69 = jsonValue66.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue70 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue66);
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = tValue64.dividedBy(tValue70);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray72 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue56, tValue71 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList73 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean74 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList73, tValueArray72);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap75 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue76 = leftAlign47.executeReturnFunction(tContext48, tMemory49, stringLocated50, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList73, strMap75);
        net.sourceforge.plantuml.json.JsonValue jsonValue78 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = jsonValue78.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue78);
        boolean boolean81 = jsonValue78.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue78);
        net.sourceforge.plantuml.json.JsonValue jsonValue84 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue85 = jsonValue84.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue84);
        boolean boolean87 = jsonValue84.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue88 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue84);
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = tValue82.dividedBy(tValue88);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray90 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue16, tValue24, tValue36, tValue76, tValue89 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList91 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean92 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList91, tValueArray90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap93 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue94 = setVariableValue6.executeReturnFunction(tContext7, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal8, stringLocated10, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList91, strMap93);
        boolean boolean95 = tMemoryGlobal0.areAllIfOk(tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal8);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(trie2);
        org.junit.Assert.assertNotNull(trie3);
        org.junit.Assert.assertNull(executionContextWhile4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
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
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertNotNull(jsonValue39);
        org.junit.Assert.assertNotNull(jsonValue40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(jsonValue52);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(tValue56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(tValue64);
        org.junit.Assert.assertNotNull(jsonValue66);
        org.junit.Assert.assertNotNull(jsonValue67);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertNotNull(tValue70);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValueArray72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertNotNull(tValue76);
        org.junit.Assert.assertNotNull(jsonValue78);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(jsonValue84);
        org.junit.Assert.assertNotNull(jsonValue85);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertNotNull(tValue88);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValueArray90);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + true + "'", boolean92 == true);
        org.junit.Assert.assertNotNull(tValue94);
        org.junit.Assert.assertTrue("'" + boolean95 + "' != '" + true + "'", boolean95 == true);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test333");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.COMMENT_TOKEN;
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.COMMENT_TOKEN + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.COMMENT_TOKEN));
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test334");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = jsonObject3.getString("CLOSE_PAREN_MATH{}", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not a string: true");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test335");
        net.sourceforge.plantuml.tim.builtin.IntVal intVal0 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray9 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = dollar2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = intVal0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.TContext tContext14 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal15 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean16 = tMemoryGlobal15.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie17 = tMemoryGlobal15.variablesNames3();
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        java.util.List<net.sourceforge.plantuml.tim.expression.TValue> tValueList19 = null;
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap20 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue21 = intVal0.executeReturnFunction(tContext14, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal15, stringLocated18, tValueList19, strMap20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.List.get(int)\" because \"values\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(trie17);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test336");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        net.sourceforge.plantuml.command.MultilinesStrategy multilinesStrategy6 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines4.cleanList(multilinesStrategy6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.command.MultilinesStrategy.cleanList(java.util.List)\" because \"strategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test337");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray6 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        char[] charArray8 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = net.sourceforge.plantuml.utils.Base64Coder.encodeLines(byteArray2, (int) (byte) 1, 0, (int) (byte) -1, "#");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'Z', 'A', '=', '=' });
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test338");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor5 = blocLines4.iterator();
        java.lang.Class<?> wildcardClass6 = stringLocatedItor5.getClass();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(stringLocatedItor5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test339");
        java.lang.String str1 = net.sourceforge.plantuml.utils.Base64Coder.encodeString("64ff");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "NjRmZg==" + "'", str1, "NjRmZg==");
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test340");
        java.lang.String str0 = net.sourceforge.plantuml.utils.Constant.WBS_DIRECTION;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "DIRECTION" + "'", str0, "DIRECTION");
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test341");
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
            double double9 = eTileOptional7.getH2(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test342");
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
        java.util.Map<java.lang.String, net.sourceforge.plantuml.preproc.Sub> strMap18 = null;
        net.sourceforge.plantuml.tim.TContext tContext19 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory20 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorSub codeIteratorSub21 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorSub((net.sourceforge.plantuml.tim.iterator.CodeIterator) codeIteratorIf6, strMap18, tContext19, tMemory20);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.text.StringLocated stringLocated22 = codeIteratorSub21.peek();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.peek()\" because \"this.source\" is null");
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
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test343");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE_arrow((double) 10);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test344");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        boolean boolean2 = eaterElseIf1.isTrue();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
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
        net.sourceforge.plantuml.tim.Trie trie93 = tMemoryGlobal6.variablesNames3();
        // The following exception was thrown during execution in test generation
        try {
            eaterElseIf1.analyze(tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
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
        org.junit.Assert.assertNotNull(trie93);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test345");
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
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = tMemoryGlobal9.getVariable("");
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
        org.junit.Assert.assertNull(tValue48);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test346");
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
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder12 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double13 = eTileLookAheadOrBehind5.getH1(stringBounder12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test347");
        net.sourceforge.plantuml.code.CompressionZlib compressionZlib0 = new net.sourceforge.plantuml.code.CompressionZlib();
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = compressionZlib0.compress(byteArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"in\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test348");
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
        net.sourceforge.plantuml.tim.TContext tContext36 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal37 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean38 = tMemoryGlobal37.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie39 = tMemoryGlobal37.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack40 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition41 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile42 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack40, codePosition41);
        tMemoryGlobal37.addWhile(executionContextWhile42);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach44 = tMemoryGlobal37.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated45 = null;
        java.util.List<net.sourceforge.plantuml.tim.expression.TValue> tValueList46 = null;
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap47 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue48 = tFunctionImpl33.executeReturnFunction(tContext36, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal37, stringLocated45, tValueList46, strMap47);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Map.containsKey(Object)\" because \"namedArguments\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(trie39);
        org.junit.Assert.assertNotNull(executionContextWhile42);
        org.junit.Assert.assertNull(executionContextForeach44);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test349");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.NOT_EQUALS;
        org.junit.Assert.assertNotNull(tokenOperator0);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test350");
        net.sourceforge.plantuml.tim.builtin.RetrieveProcedure retrieveProcedure0 = new net.sourceforge.plantuml.tim.builtin.RetrieveProcedure();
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
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach47 = null;
        tMemoryGlobal11.addForeach(executionContextForeach47);
        net.sourceforge.plantuml.text.StringLocated stringLocated49 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper50 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray54 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet55 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean56 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet55, strArray54);
        boolean boolean57 = upper50.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet55);
        net.sourceforge.plantuml.tim.TContext tContext58 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal59 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf60 = tMemoryGlobal59.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated61 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign62 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext63 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory64 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated65 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue67 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue68 = jsonValue67.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue67);
        boolean boolean70 = jsonValue67.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue67);
        boolean boolean72 = tValue71.toBoolean();
        boolean boolean73 = tValue71.isJson();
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
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray87 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue71, tValue86 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList88 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean89 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList88, tValueArray87);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap90 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue91 = leftAlign62.executeReturnFunction(tContext63, tMemory64, stringLocated65, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList88, strMap90);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap92 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue93 = upper50.executeReturnFunction(tContext58, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal59, stringLocated61, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList88, strMap92);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue95 = retrieveProcedure0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal11, stringLocated49, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList88, strMap94);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.TContext.getFunctionSmart(net.sourceforge.plantuml.tim.TFunctionSignature)\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNotNull(strArray54);
        org.junit.Assert.assertArrayEquals(strArray54, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertNull(executionContextIf60);
        org.junit.Assert.assertNotNull(jsonValue67);
        org.junit.Assert.assertNotNull(jsonValue68);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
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
        org.junit.Assert.assertNotNull(tValue93);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test351");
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
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorProcedure10.next();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.next()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(stringLocatedArray7);
        org.junit.Assert.assertArrayEquals(stringLocatedArray7, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test352");
        net.sourceforge.plantuml.tim.builtin.Newline newline0 = new net.sourceforge.plantuml.tim.builtin.Newline();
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
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf13 = tMemoryGlobal6.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated14 = null;
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue15 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext16 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal17 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean18 = tMemoryGlobal17.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie19 = tMemoryGlobal17.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack20 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition21 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile22 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack20, codePosition21);
        tMemoryGlobal17.addWhile(executionContextWhile22);
        net.sourceforge.plantuml.text.StringLocated stringLocated24 = null;
        net.sourceforge.plantuml.tim.builtin.IntVal intVal25 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext26 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory27 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated28 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature29 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext30 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal31 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean32 = tMemoryGlobal31.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie33 = tMemoryGlobal31.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack34 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition35 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile36 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack34, codePosition35);
        tMemoryGlobal31.addWhile(executionContextWhile36);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach38 = tMemoryGlobal31.pollForeach();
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
        net.sourceforge.plantuml.tim.expression.TValue tValue78 = feature29.executeReturnFunction(tContext30, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal31, stringLocated39, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap77);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap79 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue80 = intVal25.executeReturnFunction(tContext26, tMemory27, stringLocated28, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap79);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap81 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue82 = getVariableValue15.executeReturnFunction(tContext16, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal17, stringLocated24, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap81);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap83 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue84 = newline0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, stringLocated14, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList71, strMap83);
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(stringLocatedArray9);
        org.junit.Assert.assertArrayEquals(stringLocatedArray9, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(executionContextIf13);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(trie19);
        org.junit.Assert.assertNotNull(executionContextWhile22);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(trie33);
        org.junit.Assert.assertNotNull(executionContextWhile36);
        org.junit.Assert.assertNull(executionContextForeach38);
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
        org.junit.Assert.assertNotNull(tValue80);
        org.junit.Assert.assertNotNull(tValue82);
        org.junit.Assert.assertNotNull(tValue84);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test353");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = jsonArray7.asArray();
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray8.add((double) (byte) 1);
        int int11 = jsonArray10.size();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonArray10.get((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 10 out of bounds for length 7");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 7 + "'", int11 == 7);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test354");
        net.sourceforge.plantuml.ebnf.Brace brace2 = new net.sourceforge.plantuml.ebnf.Brace(0.0d, (double) (-1.0f));
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test355");
        net.sourceforge.plantuml.code.CompressionZlib compressionZlib0 = new net.sourceforge.plantuml.code.CompressionZlib();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray7 = net.sourceforge.plantuml.code.ByteArray.from(byteArray3);
        char[] charArray9 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, 1);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray10 = compressionZlib0.decompress(byteArray3);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.util.zip.DataFormatException: This canonical code produces an under-full Huffman code tree");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'Z', 'A', '=', '=' });
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test356");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic8 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileConcatenation0.drawU(uGraphic8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test357");
        net.sourceforge.plantuml.code.TranscoderSmartProtected transcoderSmartProtected0 = new net.sourceforge.plantuml.code.TranscoderSmartProtected();
        java.lang.String str2 = transcoderSmartProtected0.decode("NjRmZg==");
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test358");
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
        net.sourceforge.plantuml.json.PrettyPrint prettyPrint33 = net.sourceforge.plantuml.json.PrettyPrint.indentWithTabs();
        java.lang.String str34 = jsonValue1.toString((net.sourceforge.plantuml.json.WriterConfig) prettyPrint33);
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
        org.junit.Assert.assertNotNull(prettyPrint33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "\"hi!\"" + "'", str34, "\"hi!\"");
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test359");
        java.io.InputStream inputStream0 = null;
        net.sourceforge.plantuml.utils.LineLocation lineLocation2 = null;
        net.sourceforge.plantuml.utils.LineLocationImpl lineLocationImpl3 = new net.sourceforge.plantuml.utils.LineLocationImpl("64ff", lineLocation2);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.load(inputStream0, (net.sourceforge.plantuml.utils.LineLocation) lineLocationImpl3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test360");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType1 = net.sourceforge.plantuml.tim.expression.TokenType.OPERATOR;
        net.sourceforge.plantuml.json.JsonValue jsonValue3 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = jsonValue3.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue3);
        boolean boolean6 = jsonValue3.isBoolean();
        java.lang.String str7 = jsonValue3.toString();
        net.sourceforge.plantuml.tim.expression.TValue tValue8 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue3);
        net.sourceforge.plantuml.tim.expression.Token token9 = new net.sourceforge.plantuml.tim.expression.Token("[]", tokenType1, jsonValue3);
        // The following exception was thrown during execution in test generation
        try {
            int int10 = net.sourceforge.plantuml.tim.EaterForeach.size(jsonValue3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType1 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.OPERATOR + "'", tokenType1.equals(net.sourceforge.plantuml.tim.expression.TokenType.OPERATOR));
        org.junit.Assert.assertNotNull(jsonValue3);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "0" + "'", str7, "0");
        org.junit.Assert.assertNotNull(tValue8);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test361");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType0 = net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_FUNC;
        org.junit.Assert.assertTrue("'" + tokenType0 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_FUNC + "'", tokenType0.equals(net.sourceforge.plantuml.tim.expression.TokenType.OPEN_PAREN_FUNC));
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test362");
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
            net.sourceforge.plantuml.klimt.geom.MinMax minMax9 = eTileLookAheadOrBehind5.getMinMax(stringBounder8);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: class net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test363");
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
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.iterator.CodePosition codePosition11 = codeIteratorShortComment2.getCodePosition();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.getCodePosition()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(trie5);
        org.junit.Assert.assertNotNull(stringLocatedArray7);
        org.junit.Assert.assertArrayEquals(stringLocatedArray7, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test364");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.style.ISkinParam iSkinParam1 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional2 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, iSkinParam1);
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration3 = null;
        net.sourceforge.plantuml.style.Style style4 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet5 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileNot eTileNot7 = new net.sourceforge.plantuml.ebnf.ETileNot((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation0, fontConfiguration3, style4, hColorSet5, iSkinParam6);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic8 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileNot7.drawU(uGraphic8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test365");
        net.sourceforge.plantuml.code.TranscoderSmart transcoderSmart0 = new net.sourceforge.plantuml.code.TranscoderSmart();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = transcoderSmart0.decode("");
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: net.sourceforge.plantuml.code.NoPlantumlCompressionException: java.io.EOFException: Unexpected end of ZLIB input stream");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test366");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterInclude eaterInclude1 = new net.sourceforge.plantuml.tim.EaterInclude(stringLocated0);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TokenStack tokenStack2 = net.sourceforge.plantuml.tim.expression.TokenStack.eatUntilCloseParenthesisOrComma((net.sourceforge.plantuml.tim.Eater) eaterInclude1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test367");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = net.sourceforge.plantuml.utils.Base64Coder.decode("0");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Length of Base64 encoded input string is not a multiple of 4.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test368");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        executionContextIf1.setHasBeenBurn(true);
        org.junit.Assert.assertNotNull(executionContextIf1);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test369");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType2 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token8 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue4);
        java.lang.String str9 = token8.toString();
        net.sourceforge.plantuml.tim.expression.TokenType tokenType10 = token8.getTokenType();
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.Json.value(true);
        net.sourceforge.plantuml.tim.expression.Token token13 = new net.sourceforge.plantuml.tim.expression.Token('a', tokenType10, jsonValue12);
        org.junit.Assert.assertTrue("'" + tokenType2 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType2.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "CLOSE_PAREN_MATH{}" + "'", str9, "CLOSE_PAREN_MATH{}");
        org.junit.Assert.assertTrue("'" + tokenType10 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType10.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue12);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test370");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf5 = null;
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.removeEmptyLines();
        net.sourceforge.plantuml.command.ParserPass parserPass9 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult10 = uBrexCommandEbnfMultilines0.execute(pSystemEbnf5, blocLines8, parserPass9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.PSystemEbnf.addBlocLines(net.sourceforge.plantuml.utils.BlocLines, String, String)\" because \"diagram\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test371");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated[] stringLocatedArray3 = new net.sourceforge.plantuml.text.StringLocated[] {};
        java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated> stringLocatedList4 = new java.util.ArrayList<net.sourceforge.plantuml.text.StringLocated>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4, stringLocatedArray3);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorIf codeIteratorIf6 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorIf(codeIterator0, tContext1, tMemory2, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList4);
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorIf6.next();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.next()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test372");
        net.sourceforge.plantuml.tim.iterator.CodeIterator codeIterator0 = null;
        java.util.List<net.sourceforge.plantuml.text.StringLocated> stringLocatedList1 = null;
        net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment codeIteratorShortComment2 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorShortComment(codeIterator0, stringLocatedList1);
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorShortComment2.next();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.next()\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test373");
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
        net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf27 = null;
        net.sourceforge.plantuml.utils.BlocLines blocLines29 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines30 = blocLines29.removeEmptyLines();
        java.util.List<java.lang.String> strList31 = blocLines30.getLinesAsStringForSprite();
        net.sourceforge.plantuml.command.ParserPass parserPass32 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.command.CommandExecutionResult commandExecutionResult33 = uBrexCommandEbnfMultilines0.execute(pSystemEbnf27, blocLines30, parserPass32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.PSystemEbnf.addBlocLines(net.sourceforge.plantuml.utils.BlocLines, String, String)\" because \"diagram\" is null");
        } catch (java.lang.NullPointerException e) {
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
        org.junit.Assert.assertNotNull(blocLines29);
        org.junit.Assert.assertNotNull(blocLines30);
        org.junit.Assert.assertNotNull(strList31);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test374");
        net.sourceforge.plantuml.tim.builtin.Lighten lighten0 = new net.sourceforge.plantuml.tim.builtin.Lighten();
        java.util.Set<java.lang.String> strSet2 = null;
        boolean boolean3 = lighten0.canCover(10, strSet2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test375");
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
        java.lang.String str21 = diagramSourceCompressor1.compress("T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
        org.junit.Assert.assertNotNull(transcoder5);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertNotNull(transcoder15);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause" + "'", str17, "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA" + "'", str21, "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test376");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines5.subList((int) 'a', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: toIndex = 100");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test377");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray8 = net.sourceforge.plantuml.json.JsonArray.unmodifiableArray(jsonArray7);
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor11 = blocLines10.iterator();
        boolean boolean12 = jsonArray8.equals((java.lang.Object) stringLocatedItor11);
        boolean boolean13 = jsonArray8.isTrue();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray8);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(stringLocatedItor11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test378");
        net.sourceforge.plantuml.ebnf.Symbol symbol0 = net.sourceforge.plantuml.ebnf.Symbol.TERMINATION;
        net.sourceforge.plantuml.ebnf.Token token2 = new net.sourceforge.plantuml.ebnf.Token(symbol0, "0");
        java.lang.String str3 = token2.getData();
        org.junit.Assert.assertTrue("'" + symbol0 + "' != '" + net.sourceforge.plantuml.ebnf.Symbol.TERMINATION + "'", symbol0.equals(net.sourceforge.plantuml.ebnf.Symbol.TERMINATION));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0" + "'", str3, "0");
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test379");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterIncludeDef eaterIncludeDef1 = new net.sourceforge.plantuml.tim.EaterIncludeDef(stringLocated0);
        java.lang.String str2 = eaterIncludeDef1.getLocation();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean5 = tMemoryGlobal4.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie6 = tMemoryGlobal4.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack7 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition8 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile9 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack7, codePosition8);
        tMemoryGlobal4.addWhile(executionContextWhile9);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach11 = tMemoryGlobal4.pollForeach();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue12 = eaterIncludeDef1.eatExpression(tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(trie6);
        org.junit.Assert.assertNotNull(executionContextWhile9);
        org.junit.Assert.assertNull(executionContextForeach11);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test380");
        net.sourceforge.plantuml.utils.StartUtils startUtils0 = new net.sourceforge.plantuml.utils.StartUtils();
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test381");
        net.sourceforge.plantuml.tim.builtin.RightAlign rightAlign0 = new net.sourceforge.plantuml.tim.builtin.RightAlign();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach4 = null;
        tMemoryGlobal2.addForeach(executionContextForeach4);
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = null;
        net.sourceforge.plantuml.tim.builtin.SetVariableValue setVariableValue7 = new net.sourceforge.plantuml.tim.builtin.SetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext8 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal9 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean10 = tMemoryGlobal9.isEmpty();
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
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue34 = jsonValue33.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue33);
        boolean boolean36 = jsonValue33.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue37 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue33);
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = tValue31.dividedBy(tValue37);
        net.sourceforge.plantuml.json.JsonValue jsonValue40 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = jsonValue40.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue40);
        boolean boolean43 = jsonValue40.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue44 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue40);
        boolean boolean45 = tValue44.toBoolean();
        boolean boolean46 = tValue44.isJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = tValue37.equalsOperation(tValue44);
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign48 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext49 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory50 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated51 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue53 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue54 = jsonValue53.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue53);
        boolean boolean56 = jsonValue53.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue57 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue53);
        boolean boolean58 = tValue57.toBoolean();
        boolean boolean59 = tValue57.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue61 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue62 = jsonValue61.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue61);
        boolean boolean64 = jsonValue61.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue61);
        net.sourceforge.plantuml.json.JsonValue jsonValue67 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue68 = jsonValue67.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue67);
        boolean boolean70 = jsonValue67.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue67);
        net.sourceforge.plantuml.tim.expression.TValue tValue72 = tValue65.dividedBy(tValue71);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray73 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue57, tValue72 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList74 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean75 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList74, tValueArray73);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap76 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = leftAlign48.executeReturnFunction(tContext49, tMemory50, stringLocated51, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList74, strMap76);
        net.sourceforge.plantuml.json.JsonValue jsonValue79 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue80 = jsonValue79.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue79);
        boolean boolean82 = jsonValue79.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue79);
        net.sourceforge.plantuml.json.JsonValue jsonValue85 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue86 = jsonValue85.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue85);
        boolean boolean88 = jsonValue85.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue89 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue85);
        net.sourceforge.plantuml.tim.expression.TValue tValue90 = tValue83.dividedBy(tValue89);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray91 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue17, tValue25, tValue37, tValue77, tValue90 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList92 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean93 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList92, tValueArray91);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap94 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue95 = setVariableValue7.executeReturnFunction(tContext8, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal9, stringLocated11, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList92, strMap94);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap96 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue97 = rightAlign0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated6, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList92, strMap96);
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf98 = tMemoryGlobal2.peekIf();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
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
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertNotNull(jsonValue34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(tValue37);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(jsonValue40);
        org.junit.Assert.assertNotNull(jsonValue41);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(tValue44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertNotNull(jsonValue53);
        org.junit.Assert.assertNotNull(jsonValue54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(tValue57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(jsonValue61);
        org.junit.Assert.assertNotNull(jsonValue62);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(jsonValue67);
        org.junit.Assert.assertNotNull(jsonValue68);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(tValue72);
        org.junit.Assert.assertNotNull(tValueArray73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(jsonValue79);
        org.junit.Assert.assertNotNull(jsonValue80);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(jsonValue85);
        org.junit.Assert.assertNotNull(jsonValue86);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(tValue89);
        org.junit.Assert.assertNotNull(tValue90);
        org.junit.Assert.assertNotNull(tValueArray91);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + true + "'", boolean93 == true);
        org.junit.Assert.assertNotNull(tValue95);
        org.junit.Assert.assertNotNull(tValue97);
        org.junit.Assert.assertNull(executionContextIf98);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test382");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore6 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double8 = eTileOneOrMore6.getWidth(stringBounder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getWidth(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test383");
        int int1 = net.sourceforge.plantuml.code.AsciiEncoder.decode6bit('0');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test384");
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
        boolean boolean37 = tFunctionImpl33.hasBody();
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
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test385");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw("\u9eff");
        char[] charArray4 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray1, (int) '0', 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray7 = net.sourceforge.plantuml.utils.Base64Coder.decode(charArray4, (int) (byte) 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Length of Base64 encoded input string is not a multiple of 4.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertNotNull(charArray4);
// flaky "3) test385(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertArrayEquals(charArray4, new char[] { 'f', 'Q', '=', '=' });
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test386");
        net.sourceforge.plantuml.tim.TContext tContext0 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory1 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated2 = null;
        net.sourceforge.plantuml.tim.VariableManager variableManager3 = new net.sourceforge.plantuml.tim.VariableManager(tContext0, tMemory1, stringLocated2);
        java.lang.StringBuilder stringBuilder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int7 = variableManager3.replaceVariables("2cGA", (-1), stringBuilder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.TMemory.variablesNames3()\" because \"this.memory\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test387");
        net.sourceforge.plantuml.utils.StringTrie<net.sourceforge.plantuml.tim.builtin.GetJsonKey> getJsonKeyStringTrie0 = new net.sourceforge.plantuml.utils.StringTrie<net.sourceforge.plantuml.tim.builtin.GetJsonKey>();
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test388");
        net.sourceforge.plantuml.ebnf.CommandCommentMultilines2 commandCommentMultilines2_0 = new net.sourceforge.plantuml.ebnf.CommandCommentMultilines2();
        java.util.Collection<java.lang.String> strCollection1 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        java.util.Collection<java.lang.String> strCollection2 = commandCommentMultilines2_0.mandatoryFirstTokensSlow();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.removeEmptyLines();
        java.util.List<java.lang.String> strList6 = blocLines5.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator7 = blocLines5.spliterator();
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = blocLines5.trimSmart((int) (short) 0);
        java.lang.String str10 = commandCommentMultilines2_0.explain(blocLines5);
        org.junit.Assert.assertNotNull(strCollection1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(stringLocatedSpliterator7);
        org.junit.Assert.assertNotNull(blocLines9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Adding an EBNF documentation comment with 1 lines of text" + "'", str10, "Adding an EBNF documentation comment with 1 lines of text");
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test389");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition1 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile2 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack0, codePosition1);
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack3 = tokenStack0.withoutSpace();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TokenStack tokenStack5 = tokenStack0.subTokenStack((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: fromIndex = -1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(executionContextWhile2);
        org.junit.Assert.assertNotNull(tokenStack3);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test390");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value(1);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test391");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.SignatureUtils.getMD5raw("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 114, (byte) -5, (byte) -77, (byte) -21, (byte) 30, (byte) -111, (byte) 40, (byte) -98, (byte) 43, (byte) 124, (byte) -55, (byte) -35, (byte) -122, (byte) 34, (byte) -121, (byte) -11 });
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test392");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        boolean boolean2 = eaterElseIf1.isTrue();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = eaterElseIf1.eatAndGetQuotedString();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test393");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value((float) 100L);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test394");
        net.sourceforge.plantuml.core.UmlSource umlSource0 = null;
        net.sourceforge.plantuml.preproc.PreprocessingArtifact preprocessingArtifact1 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.PSystemEbnf pSystemEbnf2 = new net.sourceforge.plantuml.ebnf.PSystemEbnf(umlSource0, preprocessingArtifact1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test395");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isPauseDirective("NjRmZg==");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test396");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterAssert eaterAssert1 = new net.sourceforge.plantuml.tim.EaterAssert(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature3 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal5.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie7 = tMemoryGlobal5.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack8 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition9 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile10 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack8, codePosition9);
        tMemoryGlobal5.addWhile(executionContextWhile10);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach12 = tMemoryGlobal5.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated13 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline14 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext15 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal16 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean17 = tMemoryGlobal16.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign19 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext20 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory21 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated22 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = jsonValue24.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue24);
        boolean boolean27 = jsonValue24.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue28 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue24);
        boolean boolean29 = tValue28.toBoolean();
        boolean boolean30 = tValue28.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = jsonValue32.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue32);
        boolean boolean35 = jsonValue32.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue32);
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue39 = jsonValue38.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue38);
        boolean boolean41 = jsonValue38.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue38);
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = tValue36.dividedBy(tValue42);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray44 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue28, tValue43 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList45 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean46 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, tValueArray44);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap47 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = leftAlign19.executeReturnFunction(tContext20, tMemory21, stringLocated22, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap47);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap49 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = breakline14.executeReturnFunction(tContext15, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal16, stringLocated18, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap49);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap51 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue52 = feature3.executeReturnFunction(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5, stringLocated13, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap51);
        // The following exception was thrown during execution in test generation
        try {
            eaterAssert1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(executionContextWhile10);
        org.junit.Assert.assertNull(executionContextForeach12);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(tValue28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(jsonValue38);
        org.junit.Assert.assertNotNull(jsonValue39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(tValue42);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertNotNull(tValueArray44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(tValue48);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertNotNull(tValue52);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test397");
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
        net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction codeIteratorReturnFunction17 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction(codeIterator0, tContext7, tMemory8, functionsSet9, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList14);
        net.sourceforge.plantuml.tim.iterator.CodeIteratorInnerComment codeIteratorInnerComment18 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorInnerComment(codeIterator0);
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(stringLocatedArray13);
        org.junit.Assert.assertArrayEquals(stringLocatedArray13, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test398");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore6 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic7 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileOneOrMore6.drawU(uGraphic7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test399");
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
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument32 = new net.sourceforge.plantuml.tim.TFunctionArgument("2cGA", tValue31);
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument33 = new net.sourceforge.plantuml.tim.TFunctionArgument("2cGA", tValue31);
        java.lang.String str34 = tFunctionArgument33.toString();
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
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "ARG:2cGA" + "'", str34, "ARG:2cGA");
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test400");
        net.sourceforge.plantuml.tim.builtin.Percent percent0 = new net.sourceforge.plantuml.tim.builtin.Percent();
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
        boolean boolean22 = percent0.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet17);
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
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test401");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.ebnf.ETileOneOrMore eTileOneOrMore1 = new net.sourceforge.plantuml.ebnf.ETileOneOrMore(eTile0);
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder2 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double3 = eTileOneOrMore1.getH2(stringBounder2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH2(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test402");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        boolean boolean4 = uBrexCommandEbnfMultilines0.isCommandForbidden(blocLines2);
        net.sourceforge.plantuml.command.ParserPass parserPass5 = null;
        boolean boolean6 = uBrexCommandEbnfMultilines0.isEligibleFor(parserPass5);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test403");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.ebnf.ETile eTile8 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration9 = null;
        net.sourceforge.plantuml.style.Style style10 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet11 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind13 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile8, fontConfiguration9, style10, hColorSet11, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam14 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional15 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind13, iSkinParam14);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam16 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional2 eTileOptional2_17 = new net.sourceforge.plantuml.ebnf.ETileOptional2((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind13, iSkinParam16);
        net.sourceforge.plantuml.style.ISkinParam iSkinParam18 = null;
        net.sourceforge.plantuml.ebnf.ETileZeroOrMore eTileZeroOrMore19 = new net.sourceforge.plantuml.ebnf.ETileZeroOrMore((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind13, iSkinParam18);
        // The following exception was thrown during execution in test generation
        try {
            eTileOptional7.push((net.sourceforge.plantuml.ebnf.ETile) eTileZeroOrMore19);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test404");
        net.sourceforge.plantuml.code.DiagramSourceCompressor diagramSourceCompressor0 = new net.sourceforge.plantuml.code.DiagramSourceCompressor();
        java.lang.String str2 = diagramSourceCompressor0.decompress("");
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test405");
        net.sourceforge.plantuml.klimt.shape.UDrawable uDrawable1 = net.sourceforge.plantuml.ebnf.CornerCurved.createNE((double) (byte) 100);
        org.junit.Assert.assertNotNull(uDrawable1);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test406");
        net.sourceforge.plantuml.utils.CharInspector charInspector0 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.EbnfExpression ebnfExpression4 = net.sourceforge.plantuml.ebnf.EbnfExpression.create(charInspector0, false, "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", "((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.utils.CharInspector.peek(int)\" because \"it\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test407");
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
            net.sourceforge.plantuml.text.StringLocated stringLocated18 = codeIteratorIf6.peek();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.peek()\" because \"this.source\" is null");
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
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test408");
        java.time.DayOfWeek dayOfWeek0 = null;
        java.util.Locale locale1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = net.sourceforge.plantuml.utils.I18nTimeData.dayOfWeekShort(dayOfWeek0, locale1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Locale.getLanguage()\" because \"locale\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test409");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double2 = eTileAlternation0.getH1(stringBounder1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test410");
        net.sourceforge.plantuml.ebnf.ETileAlternation eTileAlternation0 = new net.sourceforge.plantuml.ebnf.ETileAlternation();
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic1 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileAlternation0.drawU(uGraphic1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test411");
        boolean boolean1 = net.sourceforge.plantuml.utils.StartUtils.isPauseDirective("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test412");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf1 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated0);
        boolean boolean2 = eaterElseIf1.isTrue();
        boolean boolean3 = eaterElseIf1.isTrue();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test413");
        net.sourceforge.plantuml.ebnf.Zigzag zigzag3 = new net.sourceforge.plantuml.ebnf.Zigzag(0.0d, (double) (short) -1, (double) 100L);
        net.sourceforge.plantuml.klimt.UPath uPath4 = zigzag3.pathDown();
        org.junit.Assert.assertNotNull(uPath4);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test414");
        net.sourceforge.plantuml.utils.Log.error("");
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test415");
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
        net.sourceforge.plantuml.tim.TFunctionArgument tFunctionArgument27 = new net.sourceforge.plantuml.tim.TFunctionArgument("PFy0", tValue19);
        net.sourceforge.plantuml.tim.expression.TValue tValue28 = tValue11.equalsOperation(tValue19);
        net.sourceforge.plantuml.tim.expression.Token token29 = tValue28.toToken();
        net.sourceforge.plantuml.tim.expression.TValue tValue30 = net.sourceforge.plantuml.tim.expression.TValue.fromNumber(token29);
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(tValue5);
        org.junit.Assert.assertNotNull(jsonValue7);
        org.junit.Assert.assertNotNull(jsonValue8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(tValue11);
        org.junit.Assert.assertNotNull(tValue12);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertNotNull(jsonValue16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(tValue19);
        org.junit.Assert.assertNotNull(jsonValue21);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(tValue25);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertNotNull(tValue28);
        org.junit.Assert.assertNotNull(token29);
        org.junit.Assert.assertNotNull(tValue30);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test416");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject6 = jsonObject3.remove("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonObject6.cloneMe();
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(jsonObject6);
        org.junit.Assert.assertNotNull(jsonValue7);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test417");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(false);
        executionContextIf1.nowInElse();
        executionContextIf1.nowInElse();
        org.junit.Assert.assertNotNull(executionContextIf1);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test418");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.trimSmart((int) '#');
        char char5 = blocLines4.getLastChar();
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '!' + "'", char5 == '!');
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test419");
        net.sourceforge.plantuml.tim.builtin.GetCurrentTheme getCurrentTheme0 = new net.sourceforge.plantuml.tim.builtin.GetCurrentTheme();
        net.sourceforge.plantuml.tim.builtin.LogicalNxor logicalNxor2 = new net.sourceforge.plantuml.tim.builtin.LogicalNxor();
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
        boolean boolean21 = logicalNxor2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet17);
        boolean boolean22 = getCurrentTheme0.canCover((int) (byte) 100, (java.util.Set<java.lang.String>) strSet17);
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
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test420");
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack0 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition1 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile2 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack0, codePosition1);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition3 = executionContextWhile2.getStartWhile();
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal6 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean7 = tMemoryGlobal6.isEmpty();
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach8 = null;
        tMemoryGlobal6.addForeach(executionContextForeach8);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue10 = executionContextWhile2.conditionValue(stringLocated4, tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getLocation()\" because \"location\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(executionContextWhile2);
        org.junit.Assert.assertNull(codePosition3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test421");
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal0 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = tMemoryGlobal0.peekIf();
        tMemoryGlobal0.removeVariable("ARG:2cGA");
        org.junit.Assert.assertNull(executionContextIf1);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test422");
        net.sourceforge.plantuml.tim.expression.TokenType tokenType2 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token8 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType2, jsonValue4);
        net.sourceforge.plantuml.tim.expression.TokenType tokenType10 = net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH;
        net.sourceforge.plantuml.json.JsonValue jsonValue12 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = jsonValue12.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue12);
        boolean boolean15 = jsonValue12.isBoolean();
        net.sourceforge.plantuml.tim.expression.Token token16 = new net.sourceforge.plantuml.tim.expression.Token("", tokenType10, jsonValue12);
        net.sourceforge.plantuml.tim.expression.Token token17 = new net.sourceforge.plantuml.tim.expression.Token('#', tokenType2, jsonValue12);
        boolean boolean18 = token17.getLeftAssociativity();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.TValue tValue19 = net.sourceforge.plantuml.tim.expression.TValue.fromNumber(token17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + tokenType2 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType2.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + tokenType10 + "' != '" + net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH + "'", tokenType10.equals(net.sourceforge.plantuml.tim.expression.TokenType.CLOSE_PAREN_MATH));
        org.junit.Assert.assertNotNull(jsonValue12);
        org.junit.Assert.assertNotNull(jsonValue13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test423");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterWhile eaterWhile1 = new net.sourceforge.plantuml.tim.EaterWhile(stringLocated0);
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack2 = eaterWhile1.getWhileExpression();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack3 = eaterWhile1.getWhileExpression();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper5 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray9 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = upper5.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf15 = tMemoryGlobal14.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated16 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign17 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext18 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory19 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = jsonValue22.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue22);
        boolean boolean25 = jsonValue22.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue26 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue22);
        boolean boolean27 = tValue26.toBoolean();
        boolean boolean28 = tValue26.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = jsonValue30.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue30);
        boolean boolean33 = jsonValue30.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue37 = jsonValue36.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue36);
        boolean boolean39 = jsonValue36.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue36);
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = tValue34.dividedBy(tValue40);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray42 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue26, tValue41 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList43 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean44 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, tValueArray42);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap45 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = leftAlign17.executeReturnFunction(tContext18, tMemory19, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, strMap45);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap47 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = upper5.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated16, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, strMap47);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile49 = tMemoryGlobal14.pollWhile();
        net.sourceforge.plantuml.tim.expression.TValue tValue51 = tMemoryGlobal14.getVariable("[]");
        tMemoryGlobal14.removeVariable("\u9eff");
        // The following exception was thrown during execution in test generation
        try {
            eaterWhile1.analyze(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(tokenStack2);
        org.junit.Assert.assertNull(tokenStack3);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(executionContextIf15);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertNotNull(jsonValue37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertNotNull(tValueArray42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(tValue48);
        org.junit.Assert.assertNull(executionContextWhile49);
        org.junit.Assert.assertNull(tValue51);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test424");
        net.sourceforge.plantuml.utils.SignatureUtils signatureUtils0 = new net.sourceforge.plantuml.utils.SignatureUtils();
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test425");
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
        tMemoryGlobal2.dumpDebug("PFy0\n");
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
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test426");
        boolean[] booleanArray3 = new boolean[] { false, false, true };
        net.sourceforge.plantuml.json.JsonArray jsonArray4 = net.sourceforge.plantuml.json.Json.array(booleanArray3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true });
        org.junit.Assert.assertNotNull(jsonArray4);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test427");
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
        net.sourceforge.plantuml.text.StringLocated stringLocated36 = null;
        // The following exception was thrown during execution in test generation
        try {
            tFunctionImpl33.addBody(stringLocated36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getType()\" because \"s\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test428");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterReturn eaterReturn1 = new net.sourceforge.plantuml.tim.EaterReturn(stringLocated0);
        net.sourceforge.plantuml.tim.expression.TValue tValue2 = eaterReturn1.getValue2();
        org.junit.Assert.assertNull(tValue2);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test429");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = blocLines2.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.trim();
        net.sourceforge.plantuml.text.StringLocated stringLocated6 = null;
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines4.add(stringLocated6);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.eventuallyMoveAllEmptyBracket();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getTrimmed()\" because \"line\" is null");
        } catch (java.lang.NullPointerException e) {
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
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test430");
        net.sourceforge.plantuml.tim.builtin.NewlineShort newlineShort0 = new net.sourceforge.plantuml.tim.builtin.NewlineShort();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory2 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated3 = null;
        net.sourceforge.plantuml.tim.builtin.Strlen strlen4 = new net.sourceforge.plantuml.tim.builtin.Strlen();
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal6 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean7 = tMemoryGlobal6.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie8 = tMemoryGlobal6.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack9 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition10 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile11 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack9, codePosition10);
        tMemoryGlobal6.addWhile(executionContextWhile11);
        net.sourceforge.plantuml.text.StringLocated stringLocated13 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline14 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext15 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal16 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean17 = tMemoryGlobal16.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated18 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign19 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext20 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory21 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated22 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue24 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue25 = jsonValue24.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue24);
        boolean boolean27 = jsonValue24.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue28 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue24);
        boolean boolean29 = tValue28.toBoolean();
        boolean boolean30 = tValue28.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue32 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue33 = jsonValue32.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue32);
        boolean boolean35 = jsonValue32.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue36 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue32);
        net.sourceforge.plantuml.json.JsonValue jsonValue38 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue39 = jsonValue38.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue38);
        boolean boolean41 = jsonValue38.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue38);
        net.sourceforge.plantuml.tim.expression.TValue tValue43 = tValue36.dividedBy(tValue42);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray44 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue28, tValue43 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList45 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean46 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, tValueArray44);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap47 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = leftAlign19.executeReturnFunction(tContext20, tMemory21, stringLocated22, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap47);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap49 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = breakline14.executeReturnFunction(tContext15, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal16, stringLocated18, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap49);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap51 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue52 = strlen4.executeReturnFunction(tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, stringLocated13, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap51);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap53 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue54 = newlineShort0.executeReturnFunction(tContext1, tMemory2, stringLocated3, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList45, strMap53);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(trie8);
        org.junit.Assert.assertNotNull(executionContextWhile11);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(jsonValue24);
        org.junit.Assert.assertNotNull(jsonValue25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(tValue28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(jsonValue32);
        org.junit.Assert.assertNotNull(jsonValue33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(tValue36);
        org.junit.Assert.assertNotNull(jsonValue38);
        org.junit.Assert.assertNotNull(jsonValue39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(tValue42);
        org.junit.Assert.assertNotNull(tValue43);
        org.junit.Assert.assertNotNull(tValueArray44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(tValue48);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertNotNull(tValue52);
        org.junit.Assert.assertNotNull(tValue54);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test431");
        net.sourceforge.plantuml.ebnf.ETile eTile0 = null;
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration1 = null;
        net.sourceforge.plantuml.style.Style style2 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet3 = null;
        net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind eTileLookAheadOrBehind5 = new net.sourceforge.plantuml.ebnf.ETileLookAheadOrBehind(eTile0, fontConfiguration1, style2, hColorSet3, "");
        net.sourceforge.plantuml.style.ISkinParam iSkinParam6 = null;
        net.sourceforge.plantuml.ebnf.ETileOptional eTileOptional7 = new net.sourceforge.plantuml.ebnf.ETileOptional((net.sourceforge.plantuml.ebnf.ETile) eTileLookAheadOrBehind5, iSkinParam6);
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation8 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder9 = null;
        double double10 = eTileConcatenation8.getWidth(stringBounder9);
        // The following exception was thrown during execution in test generation
        try {
            eTileLookAheadOrBehind5.push((net.sourceforge.plantuml.ebnf.ETile) eTileConcatenation8);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 0.0d + "'", double10 == 0.0d);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test432");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        boolean boolean7 = jsonObject3.getBoolean("Empty description", false);
        java.lang.String str10 = jsonObject3.getString("hi!", "Empty description");
        long[] longArray13 = new long[] { (byte) 10 };
        net.sourceforge.plantuml.json.JsonArray jsonArray14 = net.sourceforge.plantuml.json.Json.array(longArray13);
        net.sourceforge.plantuml.json.JsonObject jsonObject15 = jsonObject3.set("[]", (net.sourceforge.plantuml.json.JsonValue) jsonArray14);
        net.sourceforge.plantuml.json.JsonValue jsonValue17 = jsonObject15.get("Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Empty description" + "'", str10, "Empty description");
        org.junit.Assert.assertNotNull(longArray13);
        org.junit.Assert.assertArrayEquals(longArray13, new long[] { 10L });
        org.junit.Assert.assertNotNull(jsonArray14);
        org.junit.Assert.assertNotNull(jsonObject15);
        org.junit.Assert.assertNull(jsonValue17);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test433");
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
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder12 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double13 = eTileLookAheadOrBehind5.getH1(stringBounder12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.ebnf.ETile.getH1(net.sourceforge.plantuml.klimt.font.StringBounder)\" because \"this.orig\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test434");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray7.set((-1), true);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test435");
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
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic12 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileWithCircles11.drawU(uGraphic12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test436");
        net.sourceforge.plantuml.ebnf.ETileConcatenation eTileConcatenation0 = new net.sourceforge.plantuml.ebnf.ETileConcatenation();
        net.sourceforge.plantuml.klimt.font.StringBounder stringBounder1 = null;
        double double2 = eTileConcatenation0.getWidth(stringBounder1);
        net.sourceforge.plantuml.klimt.UShapeKind uShapeKind3 = eTileConcatenation0.getShapeKind();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.ebnf.ETile eTile4 = eTileConcatenation0.getFirst();
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
        org.junit.Assert.assertTrue("'" + uShapeKind3 + "' != '" + net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN + "'", uShapeKind3.equals(net.sourceforge.plantuml.klimt.UShapeKind.UNKNOWN));
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test437");
        net.sourceforge.plantuml.tim.expression.Token token0 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated1 = null;
        net.sourceforge.plantuml.tim.EaterElseIf eaterElseIf2 = new net.sourceforge.plantuml.tim.EaterElseIf(stringLocated1);
        boolean boolean3 = eaterElseIf2.isTrue();
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.expression.Token token5 = net.sourceforge.plantuml.tim.expression.TokenType.eatOneToken(token0, (net.sourceforge.plantuml.tim.Eater) eaterElseIf2, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test438");
        net.sourceforge.plantuml.utils.Position position0 = net.sourceforge.plantuml.utils.Position.BOTTOM;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.Direction direction1 = position0.reverseDirection();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + position0 + "' != '" + net.sourceforge.plantuml.utils.Position.BOTTOM + "'", position0.equals(net.sourceforge.plantuml.utils.Position.BOTTOM));
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test439");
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
        tMemoryGlobal9.removeVariable("64ff");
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
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test440");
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
        java.util.Map<net.sourceforge.plantuml.tim.TFunctionSignature, net.sourceforge.plantuml.tim.TFunction> tFunctionSignatureMap40 = functionsSet0.functions();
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
        org.junit.Assert.assertNotNull(tFunctionSignatureMap40);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test441");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = blocLines1.removeEmptyLines();
        java.util.List<java.lang.String> strList3 = blocLines2.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration4 = null;
        net.sourceforge.plantuml.style.Style style5 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet6 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam7 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut8 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList3, fontConfiguration4, style5, hColorSet6, iSkinParam7);
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines11 = blocLines10.removeEmptyLines();
        java.util.List<java.lang.String> strList12 = blocLines11.getLinesAsStringForSprite();
        net.sourceforge.plantuml.klimt.font.FontConfiguration fontConfiguration13 = null;
        net.sourceforge.plantuml.style.Style style14 = null;
        net.sourceforge.plantuml.klimt.color.HColorSet hColorSet15 = null;
        net.sourceforge.plantuml.style.ISkinParam iSkinParam16 = null;
        net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut eTileRegexGroupAllBut17 = new net.sourceforge.plantuml.ebnf.ETileRegexGroupAllBut(strList12, fontConfiguration13, style14, hColorSet15, iSkinParam16);
        // The following exception was thrown during execution in test generation
        try {
            eTileRegexGroupAllBut8.push((net.sourceforge.plantuml.ebnf.ETile) eTileRegexGroupAllBut17);
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: null");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(blocLines10);
        org.junit.Assert.assertNotNull(blocLines11);
        org.junit.Assert.assertNotNull(strList12);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test442");
        java.lang.String str1 = net.sourceforge.plantuml.utils.Base64Coder.encodeString("Adding an EBNF documentation comment with 1 lines of text");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "QWRkaW5nIGFuIEVCTkYgZG9jdW1lbnRhdGlvbiBjb21tZW50IHdpdGggMSBsaW5lcyBvZiB0ZXh0" + "'", str1, "QWRkaW5nIGFuIEVCTkYgZG9jdW1lbnRhdGlvbiBjb21tZW50IHdpdGggMSBsaW5lcyBvZiB0ZXh0");
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test443");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean2 = net.sourceforge.plantuml.tim.VariableManager.justAfterBackslashN("", (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 98 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test444");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterWhile eaterWhile1 = new net.sourceforge.plantuml.tim.EaterWhile(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal3 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean4 = tMemoryGlobal3.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            eaterWhile1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test445");
        byte[] byteArray1 = net.sourceforge.plantuml.utils.SignatureUtils.getMD5raw("ARG:2cGA");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 84, (byte) 8, (byte) 96, (byte) -117, (byte) 93, (byte) 39, (byte) -35, (byte) -31, (byte) -70, (byte) -71, (byte) -94, (byte) 21, (byte) -86, (byte) 58, (byte) 95, (byte) 39 });
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test446");
        net.sourceforge.plantuml.utils.BlocLines blocLines1 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines3 = blocLines1.addString("CLOSE_PAREN_MATH{}");
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines1.removeFewChars(100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines3);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test447");
        net.sourceforge.plantuml.tim.builtin.LogicalOr logicalOr0 = new net.sourceforge.plantuml.tim.builtin.LogicalOr();
        net.sourceforge.plantuml.tim.builtin.Lower lower2 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray5 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet6 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet6, strArray5);
        boolean boolean8 = lower2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet6);
        boolean boolean9 = logicalOr0.canCover((int) (byte) 10, (java.util.Set<java.lang.String>) strSet6);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test448");
        net.sourceforge.plantuml.tim.expression.TokenOperator tokenOperator0 = net.sourceforge.plantuml.tim.expression.TokenOperator.LESS_THAN_OR_EQUALS;
        net.sourceforge.plantuml.tim.expression.TValue tValue2 = net.sourceforge.plantuml.tim.expression.TValue.fromString("");
        net.sourceforge.plantuml.json.JsonValue jsonValue4 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue5 = jsonValue4.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue4);
        boolean boolean7 = jsonValue4.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue8 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue4);
        boolean boolean9 = tValue8.toBoolean();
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
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = tValue8.notEquals(tValue39);
        net.sourceforge.plantuml.json.JsonValue jsonValue41 = tValue40.toJson();
        net.sourceforge.plantuml.tim.expression.TValue tValue42 = tokenOperator0.operate(tValue2, tValue40);
        org.junit.Assert.assertNotNull(tokenOperator0);
        org.junit.Assert.assertNotNull(tValue2);
        org.junit.Assert.assertNotNull(jsonValue4);
        org.junit.Assert.assertNotNull(jsonValue5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(tValue8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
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
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNull(jsonValue41);
        org.junit.Assert.assertNotNull(tValue42);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test449");
        net.sourceforge.plantuml.ebnf.UBrexCommandComment uBrexCommandComment0 = new net.sourceforge.plantuml.ebnf.UBrexCommandComment();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        net.sourceforge.plantuml.command.CommandControl commandControl4 = uBrexCommandComment0.isValid(blocLines2);
        java.util.Collection<java.lang.String> strCollection5 = uBrexCommandComment0.mandatoryFirstTokensSlow();
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + commandControl4 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl4.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(strCollection5);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test450");
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf1 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(true);
        executionContextIf1.nowInSomeElseIf();
        boolean boolean3 = executionContextIf1.conditionIsOkHere();
        org.junit.Assert.assertNotNull(executionContextIf1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test451");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf(0L);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test452");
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
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test453");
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
        boolean boolean22 = tValue11.toBoolean();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test454");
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
        net.sourceforge.plantuml.tim.TFunctionImpl tFunctionImpl40 = functionsSet0.pendingFunction();
        net.sourceforge.plantuml.tim.TContext tContext41 = null;
        net.sourceforge.plantuml.tim.builtin.Upper upper42 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet47 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean48 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet47, strArray46);
        boolean boolean49 = upper42.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet47);
        net.sourceforge.plantuml.tim.TContext tContext50 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal51 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf52 = tMemoryGlobal51.peekIf();
        net.sourceforge.plantuml.text.StringLocated stringLocated53 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign54 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext55 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory56 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated57 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue59 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue60 = jsonValue59.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue59);
        boolean boolean62 = jsonValue59.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue63 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue59);
        boolean boolean64 = tValue63.toBoolean();
        boolean boolean65 = tValue63.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue67 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue68 = jsonValue67.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue67);
        boolean boolean70 = jsonValue67.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue71 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue67);
        net.sourceforge.plantuml.json.JsonValue jsonValue73 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue74 = jsonValue73.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue73);
        boolean boolean76 = jsonValue73.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue77 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue73);
        net.sourceforge.plantuml.tim.expression.TValue tValue78 = tValue71.dividedBy(tValue77);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray79 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue63, tValue78 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList80 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean81 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList80, tValueArray79);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap82 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue83 = leftAlign54.executeReturnFunction(tContext55, tMemory56, stringLocated57, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList80, strMap82);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap84 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue85 = upper42.executeReturnFunction(tContext50, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal51, stringLocated53, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList80, strMap84);
        net.sourceforge.plantuml.tim.StringEater stringEater87 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated88 = stringEater87.getStringLocated();
        // The following exception was thrown during execution in test generation
        try {
            functionsSet0.executeDeclareReturnFunction(tContext41, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal51, stringLocated88);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.tim.EaterException; message: a001");
        } catch (net.sourceforge.plantuml.tim.EaterException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNull(tFunctionImpl40);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNull(executionContextIf52);
        org.junit.Assert.assertNotNull(jsonValue59);
        org.junit.Assert.assertNotNull(jsonValue60);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(tValue63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(jsonValue67);
        org.junit.Assert.assertNotNull(jsonValue68);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(tValue71);
        org.junit.Assert.assertNotNull(jsonValue73);
        org.junit.Assert.assertNotNull(jsonValue74);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertNotNull(tValue77);
        org.junit.Assert.assertNotNull(tValue78);
        org.junit.Assert.assertNotNull(tValueArray79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + true + "'", boolean81 == true);
        org.junit.Assert.assertNotNull(tValue83);
        org.junit.Assert.assertNotNull(tValue85);
        org.junit.Assert.assertNotNull(stringLocated88);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test455");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        boolean boolean4 = jsonObject3.isEmpty();
        net.sourceforge.plantuml.json.JsonObject jsonObject7 = jsonObject3.add("64ff", (long) (byte) -1);
        int int10 = jsonObject3.getInt("#", (-1));
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(jsonObject7);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test456");
        byte[] byteArray2 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray5 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray2, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray6 = net.sourceforge.plantuml.code.ByteArray.from(byteArray2);
        java.lang.String str7 = byteArray6.toUPF9String();
        java.lang.String str8 = byteArray6.toUPF9String();
        java.lang.String str9 = byteArray6.toUPF9String();
        int int10 = byteArray6.length();
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray6);
// flaky "4) test456(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "\u9eff" + "'", str7, "\u9eff");
// flaky "2) test456(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\u9eff" + "'", str8, "\u9eff");
// flaky "1) test456(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\u9eff" + "'", str9, "\u9eff");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test457");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.json.JsonArray jsonArray10 = jsonArray7.set(1, (double) (short) 100);
        net.sourceforge.plantuml.json.JsonValue jsonValue13 = net.sourceforge.plantuml.json.Json.value(10L);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray14 = jsonArray7.set((int) (byte) 100, jsonValue13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 94, 94, 100, 1, (-1), 0 });
        org.junit.Assert.assertNotNull(jsonArray7);
        org.junit.Assert.assertNotNull(jsonArray10);
        org.junit.Assert.assertNotNull(jsonValue13);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test458");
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
            net.sourceforge.plantuml.text.StringLocated stringLocated18 = codeIteratorProcedure17.peek();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.peek()\" because \"this.source\" is null");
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
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test459");
        net.sourceforge.plantuml.utils.StringTrie<double[]> doubleArrayStringTrie0 = new net.sourceforge.plantuml.utils.StringTrie<double[]>();
        double[] doubleArray2 = new double[] {};
        net.sourceforge.plantuml.json.JsonArray jsonArray3 = net.sourceforge.plantuml.json.Json.array(doubleArray2);
        doubleArrayStringTrie0.put("SwhGDIy8B7MAgCX93Y_9BN0rhmfFyYYEqFNtC3UEgFAr34_tyGzFhafDJl4mgF1oIod9immohiek2QjqpwlqCgumBCt9CdCgB8aiAZJBAGYhACropmi70000", doubleArray2);
        double[] doubleArray6 = doubleArrayStringTrie0.get("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start");
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] {}, 1.0E-15);
        org.junit.Assert.assertNotNull(jsonArray3);
        org.junit.Assert.assertNull(doubleArray6);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test460");
        net.sourceforge.plantuml.code.Transcoder transcoder0 = net.sourceforge.plantuml.code.TranscoderUtil.getDefaultTranscoderProtectedPure();
        org.junit.Assert.assertNotNull(transcoder0);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test461");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterOption eaterOption1 = new net.sourceforge.plantuml.tim.EaterOption(stringLocated0);
        net.sourceforge.plantuml.tim.TContext tContext2 = null;
        net.sourceforge.plantuml.tim.builtin.AlwaysTrue alwaysTrue3 = new net.sourceforge.plantuml.tim.builtin.AlwaysTrue();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean6 = tMemoryGlobal5.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie7 = tMemoryGlobal5.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack8 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition9 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile10 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack8, codePosition9);
        tMemoryGlobal5.addWhile(executionContextWhile10);
        net.sourceforge.plantuml.text.StringLocated stringLocated12 = null;
        net.sourceforge.plantuml.tim.builtin.Substr substr13 = new net.sourceforge.plantuml.tim.builtin.Substr();
        net.sourceforge.plantuml.tim.builtin.Percent percent15 = new net.sourceforge.plantuml.tim.builtin.Percent();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib17 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower19 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet23 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet23, strArray22);
        boolean boolean25 = lower19.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet23);
        boolean boolean26 = getStdlib17.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet23);
        boolean boolean27 = percent15.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet23);
        boolean boolean28 = substr13.canCover(0, (java.util.Set<java.lang.String>) strSet23);
        net.sourceforge.plantuml.tim.TContext tContext29 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal30 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean31 = tMemoryGlobal30.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie32 = tMemoryGlobal30.variablesNames3();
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
        net.sourceforge.plantuml.tim.expression.TValue tValue85 = substr13.executeReturnFunction(tContext29, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal30, stringLocated33, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap84);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap86 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue87 = alwaysTrue3.executeReturnFunction(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5, stringLocated12, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList76, strMap86);
        // The following exception was thrown during execution in test generation
        try {
            eaterOption1.analyze(tContext2, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(trie7);
        org.junit.Assert.assertNotNull(executionContextWhile10);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(trie32);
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
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test462");
        net.sourceforge.plantuml.nio.PathSystem pathSystem0 = null;
        net.sourceforge.plantuml.preproc.Defines defines1 = null;
        java.nio.charset.Charset charset2 = null;
        net.sourceforge.plantuml.DefinitionsContainer definitionsContainer3 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated4 = null;
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.tim.TimLoader timLoader5 = new net.sourceforge.plantuml.tim.TimLoader(pathSystem0, defines1, charset2, definitionsContainer3, stringLocated4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test463");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean2 = net.sourceforge.plantuml.tim.VariableManager.justAfterBackslashN("((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 50 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test464");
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
        net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction codeIteratorReturnFunction17 = new net.sourceforge.plantuml.tim.iterator.CodeIteratorReturnFunction(codeIterator0, tContext7, tMemory8, functionsSet9, (java.util.List<net.sourceforge.plantuml.text.StringLocated>) stringLocatedList14);
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition18 = null;
        net.sourceforge.plantuml.tim.StringEater stringEater20 = new net.sourceforge.plantuml.tim.StringEater("Declaring an EBNF rule with 1 lines");
        net.sourceforge.plantuml.text.StringLocated stringLocated21 = stringEater20.getStringLocated();
        // The following exception was thrown during execution in test generation
        try {
            codeIteratorReturnFunction17.jumpToCodePosition(codePosition18, stringLocated21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.tim.iterator.CodeIterator.jumpToCodePosition(net.sourceforge.plantuml.tim.iterator.CodePosition, net.sourceforge.plantuml.text.StringLocated)\" because \"this.source\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringLocatedArray3);
        org.junit.Assert.assertArrayEquals(stringLocatedArray3, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(stringLocatedArray13);
        org.junit.Assert.assertArrayEquals(stringLocatedArray13, new net.sourceforge.plantuml.text.StringLocated[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(stringLocated21);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test465");
        net.sourceforge.plantuml.tim.builtin.IntVal intVal0 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray9 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = dollar2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = intVal0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.builtin.Size size15 = new net.sourceforge.plantuml.tim.builtin.Size();
        net.sourceforge.plantuml.tim.builtin.StringFunction stringFunction17 = new net.sourceforge.plantuml.tim.builtin.StringFunction();
        net.sourceforge.plantuml.tim.builtin.Lower lower19 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet23 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet23, strArray22);
        boolean boolean25 = lower19.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet23);
        boolean boolean26 = stringFunction17.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet23);
        boolean boolean27 = size15.canCover((int) 'K', (java.util.Set<java.lang.String>) strSet23);
        boolean boolean28 = intVal0.canCover((int) (short) 0, (java.util.Set<java.lang.String>) strSet23);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test466");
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
        net.sourceforge.plantuml.klimt.drawing.UGraphic uGraphic11 = null;
        // The following exception was thrown during execution in test generation
        try {
            eTileNot7.drawU(uGraphic11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.drawing.UGraphic.getStringBounder()\" because \"ug\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertNull(hColor10);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test467");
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
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf57 = net.sourceforge.plantuml.tim.ExecutionContextIf.fromValue(true);
        executionContextIf57.nowInSomeElseIf();
        tMemoryGlobal14.addIf(executionContextIf57);
        net.sourceforge.plantuml.tim.Trie trie60 = tMemoryGlobal14.variablesNames3();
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
        org.junit.Assert.assertNotNull(executionContextIf57);
        org.junit.Assert.assertNotNull(trie60);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test468");
        double double3 = net.sourceforge.plantuml.utils.MathUtils.limitation(0.0d, 0.0d, (double) 100.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test469");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterFunctionCall eaterFunctionCall3 = new net.sourceforge.plantuml.tim.EaterFunctionCall(stringLocated0, false, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = eaterFunctionCall3.getEndOfLine();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.getString()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test470");
        net.sourceforge.plantuml.tim.FunctionsSet functionsSet0 = new net.sourceforge.plantuml.tim.FunctionsSet();
        net.sourceforge.plantuml.tim.builtin.DateFunction dateFunction1 = new net.sourceforge.plantuml.tim.builtin.DateFunction();
        net.sourceforge.plantuml.tim.builtin.Upper upper3 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray7 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet8 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet8, strArray7);
        boolean boolean10 = upper3.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet8);
        boolean boolean11 = dateFunction1.canCover(1048576, (java.util.Set<java.lang.String>) strSet8);
        functionsSet0.addFunction((net.sourceforge.plantuml.tim.TFunction) dateFunction1);
        int int13 = functionsSet0.size();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test471");
        java.time.DayOfWeek dayOfWeek0 = null;
        java.util.Locale locale1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = net.sourceforge.plantuml.utils.I18nTimeData.dayOfWeekLong(dayOfWeek0, locale1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.Locale.getLanguage()\" because \"locale\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test472");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value(10L);
        long long2 = jsonValue1.asLong();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 10L + "'", long2 == 10L);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test473");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf(10.0f);
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test474");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value(100L);
        boolean boolean2 = jsonValue1.isBoolean();
        org.junit.Assert.assertNotNull(jsonValue1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test475");
        int[] intArray6 = new int[] { 94, 94, (short) 100, 1, (-1), (short) 0 };
        net.sourceforge.plantuml.json.JsonArray jsonArray7 = net.sourceforge.plantuml.json.Json.array(intArray6);
        net.sourceforge.plantuml.utils.BlocLines blocLines9 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines10 = blocLines9.removeEmptyLines();
        java.util.List<java.lang.String> strList11 = blocLines10.getLinesAsStringForSprite();
        java.util.Spliterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedSpliterator12 = blocLines10.spliterator();
        boolean boolean13 = jsonArray7.equals((java.lang.Object) blocLines10);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray16 = jsonArray7.set((int) '0', (long) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 48 out of bounds for length 6");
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
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test476");
        net.sourceforge.plantuml.tim.builtin.IntVal intVal0 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.builtin.Dollar dollar2 = new net.sourceforge.plantuml.tim.builtin.Dollar();
        java.lang.String[] strArray9 = new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" };
        java.util.LinkedHashSet<java.lang.String> strSet10 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet10, strArray9);
        boolean boolean12 = dollar2.canCover((int) '4', (java.util.Set<java.lang.String>) strSet10);
        boolean boolean13 = intVal0.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet10);
        net.sourceforge.plantuml.tim.builtin.LogicalNxor logicalNxor15 = new net.sourceforge.plantuml.tim.builtin.LogicalNxor();
        net.sourceforge.plantuml.tim.builtin.Lower lower17 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray20 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet21 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet21, strArray20);
        boolean boolean23 = lower17.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet21);
        net.sourceforge.plantuml.tim.builtin.Upper upper25 = new net.sourceforge.plantuml.tim.builtin.Upper();
        java.lang.String[] strArray29 = new java.lang.String[] { "", "hi!" };
        java.util.LinkedHashSet<java.lang.String> strSet30 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean31 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet30, strArray29);
        boolean boolean32 = upper25.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet30);
        boolean boolean33 = lower17.canCover(100, (java.util.Set<java.lang.String>) strSet30);
        boolean boolean34 = logicalNxor15.canCover((int) '4', (java.util.Set<java.lang.String>) strSet30);
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey36 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        java.lang.String[] strArray44 = new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" };
        java.util.LinkedHashSet<java.lang.String> strSet45 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean46 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet45, strArray44);
        boolean boolean47 = getJsonKey36.canCover(94, (java.util.Set<java.lang.String>) strSet45);
        boolean boolean48 = logicalNxor15.canCover((int) '@', (java.util.Set<java.lang.String>) strSet45);
        boolean boolean49 = intVal0.canCover((int) (short) -1, (java.util.Set<java.lang.String>) strSet45);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\u9eff", "CLOSE_PAREN_MATH{}", "\u9eff", "0", "\u9eff" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strArray29);
        org.junit.Assert.assertArrayEquals(strArray29, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] { "0", "0", "CLOSE_PAREN_MATH{}", "hi!", "0", "0" });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test477");
        net.sourceforge.plantuml.utils.MathUtils mathUtils0 = new net.sourceforge.plantuml.utils.MathUtils();
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test478");
        char char1 = 0; // flaky "5) test478(net.sourceforge.plantuml.randoop.RegressionTest0)": net.sourceforge.plantuml.code.AsciiEncoderBase64.encode6bit((byte) 100);
// flaky "3) test478(net.sourceforge.plantuml.randoop.RegressionTest0)":         org.junit.Assert.assertTrue("'" + char1 + "' != '" + '?' + "'", char1 == '?');
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test479");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonValue jsonValue2 = net.sourceforge.plantuml.json.JsonValue.TRUE;
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("CLOSE_PAREN_MATH{}", jsonValue2);
        net.sourceforge.plantuml.json.JsonObject jsonObject4 = jsonObject3.asObject();
        java.util.Iterator<net.sourceforge.plantuml.json.JsonObject.Member> memberItor5 = jsonObject3.iterator();
        net.sourceforge.plantuml.json.JsonValue jsonValue7 = jsonObject3.get("PFy0\n");
        org.junit.Assert.assertNotNull(jsonValue2);
        org.junit.Assert.assertNotNull(jsonObject3);
        org.junit.Assert.assertNotNull(jsonObject4);
        org.junit.Assert.assertNotNull(memberItor5);
        org.junit.Assert.assertNull(jsonValue7);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test480");
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue0 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.TContext tContext1 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal2 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean3 = tMemoryGlobal2.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie4 = tMemoryGlobal2.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack5 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition6 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile7 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack5, codePosition6);
        tMemoryGlobal2.addWhile(executionContextWhile7);
        net.sourceforge.plantuml.text.StringLocated stringLocated9 = null;
        net.sourceforge.plantuml.tim.builtin.IntVal intVal10 = new net.sourceforge.plantuml.tim.builtin.IntVal();
        net.sourceforge.plantuml.tim.TContext tContext11 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory12 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated13 = null;
        net.sourceforge.plantuml.tim.builtin.Feature feature14 = new net.sourceforge.plantuml.tim.builtin.Feature();
        net.sourceforge.plantuml.tim.TContext tContext15 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal16 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean17 = tMemoryGlobal16.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie18 = tMemoryGlobal16.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack19 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition20 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile21 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack19, codePosition20);
        tMemoryGlobal16.addWhile(executionContextWhile21);
        net.sourceforge.plantuml.tim.ExecutionContextForeach executionContextForeach23 = tMemoryGlobal16.pollForeach();
        net.sourceforge.plantuml.text.StringLocated stringLocated24 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline25 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext26 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal27 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean28 = tMemoryGlobal27.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated29 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign30 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext31 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory32 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated33 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue35 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = jsonValue35.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue35);
        boolean boolean38 = jsonValue35.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue39 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue35);
        boolean boolean40 = tValue39.toBoolean();
        boolean boolean41 = tValue39.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue43 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue44 = jsonValue43.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue43);
        boolean boolean46 = jsonValue43.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue47 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue43);
        net.sourceforge.plantuml.json.JsonValue jsonValue49 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue50 = jsonValue49.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue49);
        boolean boolean52 = jsonValue49.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue53 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue49);
        net.sourceforge.plantuml.tim.expression.TValue tValue54 = tValue47.dividedBy(tValue53);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray55 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue39, tValue54 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList56 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean57 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList56, tValueArray55);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap58 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue59 = leftAlign30.executeReturnFunction(tContext31, tMemory32, stringLocated33, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList56, strMap58);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap60 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue61 = breakline25.executeReturnFunction(tContext26, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal27, stringLocated29, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList56, strMap60);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap62 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue63 = feature14.executeReturnFunction(tContext15, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal16, stringLocated24, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList56, strMap62);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap64 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue65 = intVal10.executeReturnFunction(tContext11, tMemory12, stringLocated13, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList56, strMap64);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap66 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue67 = getVariableValue0.executeReturnFunction(tContext1, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal2, stringLocated9, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList56, strMap66);
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile68 = tMemoryGlobal2.pollWhile();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf69 = null;
        tMemoryGlobal2.addIf(executionContextIf69);
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack71 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition72 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile73 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack71, codePosition72);
        tMemoryGlobal2.addWhile(executionContextWhile73);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(trie4);
        org.junit.Assert.assertNotNull(executionContextWhile7);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(trie18);
        org.junit.Assert.assertNotNull(executionContextWhile21);
        org.junit.Assert.assertNull(executionContextForeach23);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(jsonValue35);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(tValue39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(jsonValue43);
        org.junit.Assert.assertNotNull(jsonValue44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(tValue47);
        org.junit.Assert.assertNotNull(jsonValue49);
        org.junit.Assert.assertNotNull(jsonValue50);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(tValue53);
        org.junit.Assert.assertNotNull(tValue54);
        org.junit.Assert.assertNotNull(tValueArray55);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertNotNull(tValue59);
        org.junit.Assert.assertNotNull(tValue61);
        org.junit.Assert.assertNotNull(tValue63);
        org.junit.Assert.assertNotNull(tValue65);
        org.junit.Assert.assertNotNull(tValue67);
        org.junit.Assert.assertNotNull(executionContextWhile68);
        org.junit.Assert.assertNotNull(executionContextWhile73);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test481");
        java.lang.String str1 = net.sourceforge.plantuml.utils.Base64Coder.encodeString("_2QA");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "XzJRQQ==" + "'", str1, "XzJRQQ==");
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test482");
        net.sourceforge.plantuml.code.CompressionZlibAttic compressionZlibAttic0 = new net.sourceforge.plantuml.code.CompressionZlibAttic();
        net.sourceforge.plantuml.code.AsciiEncoderBase64 asciiEncoderBase64_1 = new net.sourceforge.plantuml.code.AsciiEncoderBase64();
        net.sourceforge.plantuml.code.CompressionNone compressionNone3 = new net.sourceforge.plantuml.code.CompressionNone();
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 100, (byte) 10 };
        byte[] byteArray8 = compressionNone3.compress(byteArray7);
        byte[] byteArray9 = net.sourceforge.plantuml.utils.SignatureUtils.salting("0", byteArray8);
        java.lang.String str10 = asciiEncoderBase64_1.encode(byteArray9);
        byte[] byteArray12 = asciiEncoderBase64_1.decode("rr5nEOYOVfCnc0DZua69pW00");
        byte[] byteArray15 = new byte[] { (byte) -1, (byte) 100 };
        java.lang.String str16 = asciiEncoderBase64_1.encode(byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.code.ByteArray byteArray17 = compressionZlibAttic0.decompress(byteArray15);
            org.junit.Assert.fail("Expected exception of type net.sourceforge.plantuml.code.NoPlantumlCompressionException; message: java.io.IOException: java.util.zip.DataFormatException: invalid block type");
        } catch (net.sourceforge.plantuml.code.NoPlantumlCompressionException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 100, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA" + "'", str10, "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) -82, (byte) -66, (byte) 103, (byte) 16, (byte) -26, (byte) 14, (byte) 85, (byte) -16, (byte) -89, (byte) 115, (byte) 64, (byte) -39, (byte) -71, (byte) -82, (byte) -67, (byte) -91, (byte) 109, (byte) 52 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) -1, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "_2QA" + "'", str16, "_2QA");
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test483");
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
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign35 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.builtin.GetVariableValue getVariableValue37 = new net.sourceforge.plantuml.tim.builtin.GetVariableValue();
        net.sourceforge.plantuml.tim.builtin.GetStdlib getStdlib39 = new net.sourceforge.plantuml.tim.builtin.GetStdlib();
        net.sourceforge.plantuml.tim.builtin.Lower lower41 = new net.sourceforge.plantuml.tim.builtin.Lower();
        java.lang.String[] strArray44 = new java.lang.String[] { "" };
        java.util.LinkedHashSet<java.lang.String> strSet45 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean46 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet45, strArray44);
        boolean boolean47 = lower41.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet45);
        boolean boolean48 = getStdlib39.canCover((int) (short) 1, (java.util.Set<java.lang.String>) strSet45);
        boolean boolean49 = getVariableValue37.canCover((int) '4', (java.util.Set<java.lang.String>) strSet45);
        boolean boolean50 = leftAlign35.canCover(1048576, (java.util.Set<java.lang.String>) strSet45);
        boolean boolean51 = tFunctionImpl33.canCover((int) (byte) 10, (java.util.Set<java.lang.String>) strSet45);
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
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test484");
        net.sourceforge.plantuml.text.StringLocated stringLocated0 = null;
        net.sourceforge.plantuml.tim.EaterInclude eaterInclude1 = new net.sourceforge.plantuml.tim.EaterInclude(stringLocated0);
        java.lang.String str2 = eaterInclude1.getWhat();
        net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy preprocessorIncludeStrategy3 = eaterInclude1.getPreprocessorIncludeStrategy();
        net.sourceforge.plantuml.tim.TContext tContext4 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal5 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        net.sourceforge.plantuml.tim.ExecutionContextIf executionContextIf6 = tMemoryGlobal5.peekIf();
        // The following exception was thrown during execution in test generation
        try {
            eaterInclude1.analyze(tContext4, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.text.StringLocated.length()\" because \"this.stringLocated\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + preprocessorIncludeStrategy3 + "' != '" + net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy.DEFAULT + "'", preprocessorIncludeStrategy3.equals(net.sourceforge.plantuml.preproc2.PreprocessorIncludeStrategy.DEFAULT));
        org.junit.Assert.assertNull(executionContextIf6);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test485");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.Json.value("\"hi!\"");
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test486");
        net.sourceforge.plantuml.tim.builtin.FileExists fileExists0 = new net.sourceforge.plantuml.tim.builtin.FileExists();
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test487");
        net.sourceforge.plantuml.tim.builtin.Hex2dec hex2dec0 = new net.sourceforge.plantuml.tim.builtin.Hex2dec();
        net.sourceforge.plantuml.tim.builtin.Strlen strlen2 = new net.sourceforge.plantuml.tim.builtin.Strlen();
        net.sourceforge.plantuml.tim.TContext tContext3 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal4 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean5 = tMemoryGlobal4.isEmpty();
        net.sourceforge.plantuml.tim.Trie trie6 = tMemoryGlobal4.variablesNames3();
        net.sourceforge.plantuml.tim.expression.TokenStack tokenStack7 = new net.sourceforge.plantuml.tim.expression.TokenStack();
        net.sourceforge.plantuml.tim.iterator.CodePosition codePosition8 = null;
        net.sourceforge.plantuml.tim.ExecutionContextWhile executionContextWhile9 = net.sourceforge.plantuml.tim.ExecutionContextWhile.fromValue(tokenStack7, codePosition8);
        tMemoryGlobal4.addWhile(executionContextWhile9);
        net.sourceforge.plantuml.text.StringLocated stringLocated11 = null;
        net.sourceforge.plantuml.tim.builtin.Breakline breakline12 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext13 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal14 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean15 = tMemoryGlobal14.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated16 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign17 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext18 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory19 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated20 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = jsonValue22.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue22);
        boolean boolean25 = jsonValue22.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue26 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue22);
        boolean boolean27 = tValue26.toBoolean();
        boolean boolean28 = tValue26.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue30 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue31 = jsonValue30.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue30);
        boolean boolean33 = jsonValue30.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue34 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue30);
        net.sourceforge.plantuml.json.JsonValue jsonValue36 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue37 = jsonValue36.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue36);
        boolean boolean39 = jsonValue36.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue36);
        net.sourceforge.plantuml.tim.expression.TValue tValue41 = tValue34.dividedBy(tValue40);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray42 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue26, tValue41 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList43 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean44 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, tValueArray42);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap45 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue46 = leftAlign17.executeReturnFunction(tContext18, tMemory19, stringLocated20, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, strMap45);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap47 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue48 = breakline12.executeReturnFunction(tContext13, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal14, stringLocated16, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, strMap47);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap49 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue50 = strlen2.executeReturnFunction(tContext3, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal4, stringLocated11, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList43, strMap49);
        net.sourceforge.plantuml.tim.builtin.SplitStrRegex splitStrRegex52 = new net.sourceforge.plantuml.tim.builtin.SplitStrRegex();
        java.lang.String[] strArray66 = new java.lang.String[] { "PFy0\n", "CLOSE_PAREN_MATH{}", "CLOSE_PAREN_MATH{}", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", "[]", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "85e9d13c615f3114b3e467a327c15cf6", "CLOSE_PAREN_MATH{}", "64ff", "#", "rr5nEOYOVfCnc0DZua69pW00", "Empty description" };
        java.util.LinkedHashSet<java.lang.String> strSet67 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean68 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet67, strArray66);
        boolean boolean69 = splitStrRegex52.canCover((int) (byte) 0, (java.util.Set<java.lang.String>) strSet67);
        boolean boolean70 = strlen2.canCover((int) ' ', (java.util.Set<java.lang.String>) strSet67);
        boolean boolean71 = hex2dec0.canCover((int) (byte) 100, (java.util.Set<java.lang.String>) strSet67);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(trie6);
        org.junit.Assert.assertNotNull(executionContextWhile9);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(jsonValue30);
        org.junit.Assert.assertNotNull(jsonValue31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(tValue34);
        org.junit.Assert.assertNotNull(jsonValue36);
        org.junit.Assert.assertNotNull(jsonValue37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(tValue41);
        org.junit.Assert.assertNotNull(tValueArray42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(tValue46);
        org.junit.Assert.assertNotNull(tValue48);
        org.junit.Assert.assertNotNull(tValue50);
        org.junit.Assert.assertNotNull(strArray66);
        org.junit.Assert.assertArrayEquals(strArray66, new java.lang.String[] { "PFy0\n", "CLOSE_PAREN_MATH{}", "CLOSE_PAREN_MATH{}", "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW", "[]", "T5i-jQdkbem_2OygUvrq2Mss8U9zMTXUUQleC4A8XYI74mRihSeQlSjhcIoaC2eUkWwqmSOv89gFVMgeVYjkGAAA", "85e9d13c615f3114b3e467a327c15cf6", "CLOSE_PAREN_MATH{}", "64ff", "#", "rr5nEOYOVfCnc0DZua69pW00", "Empty description" });
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test488");
        net.sourceforge.plantuml.tim.TVariableScope tVariableScope1 = net.sourceforge.plantuml.tim.TVariableScope.lazzyParse("");
        org.junit.Assert.assertNull(tVariableScope1);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test489");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((long) '4');
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test490");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf((-1.0d));
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test491");
        net.sourceforge.plantuml.tim.builtin.GetJsonKey getJsonKey0 = new net.sourceforge.plantuml.tim.builtin.GetJsonKey();
        net.sourceforge.plantuml.tim.builtin.JsonMerge jsonMerge2 = new net.sourceforge.plantuml.tim.builtin.JsonMerge();
        net.sourceforge.plantuml.tim.builtin.Breakline breakline4 = new net.sourceforge.plantuml.tim.builtin.Breakline();
        net.sourceforge.plantuml.tim.TContext tContext5 = null;
        net.sourceforge.plantuml.tim.TMemoryGlobal tMemoryGlobal6 = new net.sourceforge.plantuml.tim.TMemoryGlobal();
        boolean boolean7 = tMemoryGlobal6.isEmpty();
        net.sourceforge.plantuml.text.StringLocated stringLocated8 = null;
        net.sourceforge.plantuml.tim.builtin.LeftAlign leftAlign9 = new net.sourceforge.plantuml.tim.builtin.LeftAlign();
        net.sourceforge.plantuml.tim.TContext tContext10 = null;
        net.sourceforge.plantuml.tim.TMemory tMemory11 = null;
        net.sourceforge.plantuml.text.StringLocated stringLocated12 = null;
        net.sourceforge.plantuml.json.JsonValue jsonValue14 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue15 = jsonValue14.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue14);
        boolean boolean17 = jsonValue14.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue18 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue14);
        boolean boolean19 = tValue18.toBoolean();
        boolean boolean20 = tValue18.isJson();
        net.sourceforge.plantuml.json.JsonValue jsonValue22 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue23 = jsonValue22.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue22);
        boolean boolean25 = jsonValue22.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue26 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue22);
        net.sourceforge.plantuml.json.JsonValue jsonValue28 = net.sourceforge.plantuml.json.JsonValue.valueOf((float) 0L);
        net.sourceforge.plantuml.json.JsonValue jsonValue29 = jsonValue28.cloneMe();
        net.sourceforge.plantuml.utils.Log.println((java.lang.Object) jsonValue28);
        boolean boolean31 = jsonValue28.isBoolean();
        net.sourceforge.plantuml.tim.expression.TValue tValue32 = net.sourceforge.plantuml.tim.expression.TValue.fromJson(jsonValue28);
        net.sourceforge.plantuml.tim.expression.TValue tValue33 = tValue26.dividedBy(tValue32);
        net.sourceforge.plantuml.tim.expression.TValue[] tValueArray34 = new net.sourceforge.plantuml.tim.expression.TValue[] { tValue18, tValue33 };
        java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue> tValueList35 = new java.util.ArrayList<net.sourceforge.plantuml.tim.expression.TValue>();
        boolean boolean36 = java.util.Collections.addAll((java.util.Collection<net.sourceforge.plantuml.tim.expression.TValue>) tValueList35, tValueArray34);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap37 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue38 = leftAlign9.executeReturnFunction(tContext10, tMemory11, stringLocated12, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList35, strMap37);
        java.util.Map<java.lang.String, net.sourceforge.plantuml.tim.expression.TValue> strMap39 = null;
        net.sourceforge.plantuml.tim.expression.TValue tValue40 = breakline4.executeReturnFunction(tContext5, (net.sourceforge.plantuml.tim.TMemory) tMemoryGlobal6, stringLocated8, (java.util.List<net.sourceforge.plantuml.tim.expression.TValue>) tValueList35, strMap39);
        net.sourceforge.plantuml.tim.builtin.JsonRemove jsonRemove42 = new net.sourceforge.plantuml.tim.builtin.JsonRemove();
        java.lang.String[] strArray56 = new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" };
        java.util.LinkedHashSet<java.lang.String> strSet57 = new java.util.LinkedHashSet<java.lang.String>();
        boolean boolean58 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strSet57, strArray56);
        boolean boolean59 = jsonRemove42.canCover((int) (short) 10, (java.util.Set<java.lang.String>) strSet57);
        boolean boolean60 = breakline4.canCover((int) 'a', (java.util.Set<java.lang.String>) strSet57);
        boolean boolean61 = jsonMerge2.canCover((int) (byte) -1, (java.util.Set<java.lang.String>) strSet57);
        boolean boolean62 = getJsonKey0.canCover(2, (java.util.Set<java.lang.String>) strSet57);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(jsonValue14);
        org.junit.Assert.assertNotNull(jsonValue15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(tValue18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(jsonValue22);
        org.junit.Assert.assertNotNull(jsonValue23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(tValue26);
        org.junit.Assert.assertNotNull(jsonValue28);
        org.junit.Assert.assertNotNull(jsonValue29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(tValue32);
        org.junit.Assert.assertNotNull(tValue33);
        org.junit.Assert.assertNotNull(tValueArray34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(tValue38);
        org.junit.Assert.assertNotNull(tValue40);
        org.junit.Assert.assertNotNull(strArray56);
        org.junit.Assert.assertArrayEquals(strArray56, new java.lang.String[] { "0", "CLOSE_PAREN_MATH{}", "rr5nEOYOVfCnc0DZua69pW00", "((?:\\W|\\<[^<>]*\\>)*)[@\\\\]unpause", "", "\u9eff", "2cGA", "0", "\u9eff", "Declaring an EBNF rule with 1 lines", "\u9eff", "[]" });
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test492");
        net.sourceforge.plantuml.ebnf.Zigzag zigzag3 = new net.sourceforge.plantuml.ebnf.Zigzag((double) 1L, (double) (byte) 100, (double) 0L);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test493");
        byte[] byteArray1 = new byte[] { (byte) 100 };
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray1, (int) (byte) 0, 1048576);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 100 });
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test494");
        net.sourceforge.plantuml.json.JsonValue jsonValue1 = net.sourceforge.plantuml.json.JsonValue.valueOf("rr5nEOYOVfCnc0DZua69pW00");
        org.junit.Assert.assertNotNull(jsonValue1);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test495");
        net.sourceforge.plantuml.code.AsciiEncoderFinalZeros asciiEncoderFinalZeros0 = new net.sourceforge.plantuml.code.AsciiEncoderFinalZeros();
        byte[] byteArray3 = new byte[] { (byte) 100, (byte) -1 };
        char[] charArray6 = net.sourceforge.plantuml.utils.Base64Coder.encode(byteArray3, (int) (byte) 0, 1);
        net.sourceforge.plantuml.code.ByteArray byteArray7 = net.sourceforge.plantuml.code.ByteArray.from(byteArray3);
        byte[] byteArray8 = net.sourceforge.plantuml.utils.SignatureUtils.getSHA512raw(byteArray3);
        java.lang.String str9 = asciiEncoderFinalZeros0.encode(byteArray8);
        net.sourceforge.plantuml.code.ByteArray byteArray10 = net.sourceforge.plantuml.code.ByteArray.from(byteArray8);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 100, (byte) -1 });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'Z', 'A', '=', '=' });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW" + "'", str9, "Bx-7pQuBXxlcWtmpE7zWbHsX-OH73XzM9WgLOWczecdH0xJFdtn9R3zktVyGnyJ3x1ulj6BqtYrq6lpVxujGnW");
        org.junit.Assert.assertNotNull(byteArray10);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test496");
        net.sourceforge.plantuml.json.JsonObject jsonObject0 = new net.sourceforge.plantuml.json.JsonObject();
        net.sourceforge.plantuml.json.JsonObject jsonObject3 = jsonObject0.add("((?:[^\\w~]|\\<[^<>]*\\>)*)[@\\\\]start", false);
        // The following exception was thrown during execution in test generation
        try {
            net.sourceforge.plantuml.json.JsonArray jsonArray4 = jsonObject3.asArray();
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: Not an array: {\"((?:[^\\\\w~]|\\\\<[^<>]*\\\\>)*)[@\\\\\\\\]start\":false}");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(jsonObject3);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test497");
        net.sourceforge.plantuml.ebnf.UBrexCommandComment uBrexCommandComment0 = new net.sourceforge.plantuml.ebnf.UBrexCommandComment();
        net.sourceforge.plantuml.utils.BlocLines blocLines2 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        java.util.Iterator<net.sourceforge.plantuml.text.StringLocated> stringLocatedItor3 = blocLines2.iterator();
        net.sourceforge.plantuml.command.CommandControl commandControl4 = uBrexCommandComment0.isValid(blocLines2);
        java.util.Collection<java.lang.String> strCollection5 = uBrexCommandComment0.mandatoryFirstTokensFast();
        boolean boolean6 = uBrexCommandComment0.syntaxWithFinalBracket();
        net.sourceforge.plantuml.command.ParserPass parserPass7 = null;
        boolean boolean8 = uBrexCommandComment0.isEligibleFor(parserPass7);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(stringLocatedItor3);
        org.junit.Assert.assertTrue("'" + commandControl4 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl4.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test498");
        net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines uBrexCommandEbnfMultilines0 = new net.sourceforge.plantuml.ebnf.UBrexCommandEbnfMultilines();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        net.sourceforge.plantuml.utils.BlocLines blocLines4 = net.sourceforge.plantuml.utils.BlocLines.singleString("hi!");
        net.sourceforge.plantuml.utils.BlocLines blocLines5 = blocLines4.removeEmptyLines();
        java.util.List<java.lang.String> strList6 = blocLines5.getLinesAsStringForSprite();
        net.sourceforge.plantuml.utils.BlocLines blocLines7 = blocLines5.eventuallyMoveBracket();
        net.sourceforge.plantuml.utils.BlocLines blocLines8 = blocLines7.trim();
        net.sourceforge.plantuml.command.CommandControl commandControl9 = uBrexCommandEbnfMultilines0.isValid(blocLines8);
        uBrexCommandEbnfMultilines0.getPatternEndToto();
        org.junit.Assert.assertNotNull(blocLines4);
        org.junit.Assert.assertNotNull(blocLines5);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(blocLines7);
        org.junit.Assert.assertNotNull(blocLines8);
        org.junit.Assert.assertTrue("'" + commandControl9 + "' != '" + net.sourceforge.plantuml.command.CommandControl.NOT_OK + "'", commandControl9.equals(net.sourceforge.plantuml.command.CommandControl.NOT_OK));
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test499");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = net.sourceforge.plantuml.utils.Base64Coder.decodeString("Adding an EBNF documentation comment with 1 lines of text");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Length of Base64 encoded input string is not a multiple of 4.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test500");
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
            double double10 = eTileRegexGroupAllBut8.getH1(stringBounder9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"net.sourceforge.plantuml.klimt.font.FontConfiguration.getFont()\" because \"this.fc\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(blocLines1);
        org.junit.Assert.assertNotNull(blocLines2);
        org.junit.Assert.assertNotNull(strList3);
    }
}
