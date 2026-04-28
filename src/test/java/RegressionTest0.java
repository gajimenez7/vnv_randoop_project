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
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test01");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test02");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        java.lang.Class<?> wildcardClass8 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test03");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        java.lang.Class<?> wildcardClass6 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test04");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        org.example.AvlNode avlNode6 = null;
        avlTree0.root = avlNode6;
        java.lang.Class<?> wildcardClass8 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test05");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        avlTree0.size = 10;
        org.example.AvlNode avlNode10 = avlTree0.root;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNull(avlNode10);
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test06");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        avlTree0.size = '4';
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test07");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        java.lang.Class<?> wildcardClass7 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test08");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        boolean boolean8 = avlTree0.generateTreeInstance();
        int int9 = avlTree0.findMin();
        int int11 = avlTree0.find(0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test09");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        avlTree0.size = 100;
        int int6 = avlTree0.findMax();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test10");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        int int2 = avlTree0.findMin();
        int int3 = avlTree0.size;
        java.lang.Class<?> wildcardClass4 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test11");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        int int2 = avlTree0.findMin();
        int int4 = avlTree0.find(100);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test12");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int2 = avlTree0.find((int) (byte) 100);
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        avlTree0.insert((-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test13");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        int int2 = avlTree0.findMin();
        int int3 = avlTree0.size;
        org.example.AvlNode avlNode4 = avlTree0.root;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNull(avlNode4);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test14");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        avlTree0.size = 100;
        avlTree0.size = 'a';
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test15");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int2 = avlTree0.find((int) (byte) 100);
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        avlTree0.insert((int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test16");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        boolean boolean8 = avlTree0.generateTreeInstance();
        org.example.AvlNode avlNode9 = avlTree0.root;
        int int11 = avlTree0.find((int) (byte) 100);
        int int12 = avlTree0.findMax();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(avlNode9);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test17");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = avlTree0.root;
        int int9 = avlTree0.size;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNull(avlNode8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test18");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        avlTree0.size = (byte) 1;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test19");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int2 = avlTree0.find((int) (byte) 100);
        avlTree0.insert((int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test20");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        java.lang.Class<?> wildcardClass3 = avlTree0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test21");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        int int2 = avlTree0.findMin();
        boolean boolean3 = avlTree0.generateTreeInstance();
        java.lang.Class<?> wildcardClass4 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test22");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.findMin();
        int int2 = avlTree0.size;
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        int int5 = avlTree0.findMax();
        int int6 = avlTree0.size;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + (-1) + "'", int1 == (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test23");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = null;
        avlTree0.root = avlNode8;
        org.example.AvlNode avlNode10 = null;
        avlTree0.root = avlNode10;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test24");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        boolean boolean8 = avlTree0.generateTreeInstance();
        org.example.AvlNode avlNode9 = null;
        avlTree0.root = avlNode9;
        int int11 = avlTree0.size;
        int int12 = avlTree0.findMax();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test25");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        org.example.AvlNode avlNode6 = null;
        avlTree0.root = avlNode6;
        int int9 = avlTree0.find((-1));
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test26");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.findMin();
        int int2 = avlTree0.size;
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        int int5 = avlTree0.findMax();
        int int6 = avlTree0.findMin();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + (-1) + "'", int1 == (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test27");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        boolean boolean8 = avlTree0.generateTreeInstance();
        int int9 = avlTree0.findMin();
        int int11 = avlTree0.find((int) (short) -1);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test28");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        int int4 = avlTree0.findMin();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test29");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        org.example.AvlNode avlNode7 = avlTree0.root;
        int int9 = avlTree0.find((int) ' ');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNull(avlNode7);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test30");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        avlTree0.insert((int) (byte) 1);
        org.example.AvlNode avlNode9 = null;
        avlTree0.root = avlNode9;
        int int11 = avlTree0.findMax();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test31");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        int int2 = avlTree0.findMin();
        boolean boolean3 = avlTree0.generateTreeInstance();
        int int5 = avlTree0.find((int) (short) 0);
        avlTree0.size = (short) 100;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test32");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int2 = avlTree0.find((int) (byte) 100);
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        org.example.AvlNode avlNode5 = null;
        avlTree0.root = avlNode5;
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test33");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        boolean boolean8 = avlTree0.generateTreeInstance();
        org.example.AvlNode avlNode9 = null;
        avlTree0.root = avlNode9;
        int int11 = avlTree0.size;
        boolean boolean12 = avlTree0.generateTreeInstance();
        int int14 = avlTree0.find((int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test34");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = null;
        avlTree0.root = avlNode8;
        int int10 = avlTree0.findMin();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test35");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMax();
        boolean boolean8 = avlTree0.generateTreeInstance();
        avlTree0.size = 100;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test36");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        int int5 = avlTree0.find(10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test37");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        avlTree0.size = 100;
        boolean boolean6 = avlTree0.generateTreeInstance();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test38");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        avlTree0.size = 10;
        int int10 = avlTree0.size;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test39");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.findMin();
        int int2 = avlTree0.size;
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        avlTree0.size = '#';
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + (-1) + "'", int1 == (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test40");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        boolean boolean1 = avlTree0.generateTreeInstance();
        int int3 = avlTree0.find((int) ' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test41");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.findMin();
        int int4 = avlTree0.size;
        boolean boolean5 = avlTree0.generateTreeInstance();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test42");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.findMin();
        int int2 = avlTree0.size;
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        boolean boolean5 = avlTree0.generateTreeInstance();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + (-1) + "'", int1 == (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test43");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.findMin();
        int int2 = avlTree0.size;
        org.example.AvlNode avlNode3 = null;
        avlTree0.root = avlNode3;
        java.lang.Class<?> wildcardClass5 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + (-1) + "'", int1 == (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test44");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.size;
        int int4 = avlTree0.findMax();
        int int5 = avlTree0.findMin();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test45");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = avlTree0.root;
        org.example.AvlNode avlNode9 = avlTree0.root;
        int int10 = avlTree0.findMax();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNull(avlNode8);
        org.junit.Assert.assertNull(avlNode9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test46");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        int int2 = avlTree0.findMin();
        boolean boolean3 = avlTree0.generateTreeInstance();
        avlTree0.insert((-1));
        org.example.AvlNode avlNode6 = avlTree0.root;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(avlNode6);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test47");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = avlTree0.root;
        org.example.AvlNode avlNode9 = null;
        avlTree0.root = avlNode9;
        org.example.AvlNode avlNode11 = avlTree0.root;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass12 = avlNode11.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNull(avlNode8);
        org.junit.Assert.assertNull(avlNode11);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test48");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = avlTree0.root;
        avlTree0.size = 0;
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNull(avlNode2);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test49");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = avlTree0.root;
        org.example.AvlNode avlNode9 = null;
        avlTree0.root = avlNode9;
        org.example.AvlNode avlNode11 = avlTree0.root;
        int int12 = avlTree0.findMax();
        org.example.AvlNode avlNode13 = null;
        avlTree0.root = avlNode13;
        int int15 = avlTree0.findMin();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNull(avlNode8);
        org.junit.Assert.assertNull(avlNode11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test50");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = null;
        avlTree0.root = avlNode8;
        int int10 = avlTree0.findMax();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test51");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        org.example.AvlNode avlNode7 = avlTree0.root;
        avlTree0.size = ' ';
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNull(avlNode7);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test52");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        org.example.AvlNode avlNode1 = null;
        avlTree0.root = avlNode1;
        int int3 = avlTree0.size;
        int int4 = avlTree0.findMax();
        int int6 = avlTree0.find(100);
        org.example.AvlNode avlNode7 = avlTree0.root;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNull(avlNode7);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test53");
        org.example.AvlTree avlTree0 = new org.example.AvlTree();
        int int1 = avlTree0.size;
        org.example.AvlNode avlNode2 = null;
        avlTree0.root = avlNode2;
        avlTree0.size = (byte) 10;
        int int6 = avlTree0.findMin();
        int int7 = avlTree0.findMin();
        org.example.AvlNode avlNode8 = avlTree0.root;
        org.example.AvlNode avlNode9 = null;
        avlTree0.root = avlNode9;
        org.example.AvlNode avlNode11 = avlTree0.root;
        int int12 = avlTree0.findMax();
        org.example.AvlNode avlNode13 = null;
        avlTree0.root = avlNode13;
        java.lang.Class<?> wildcardClass15 = avlTree0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNull(avlNode8);
        org.junit.Assert.assertNull(avlNode11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass15);
    }
}
