import org.example.AvlTree;
import org.junit.Test;

/* @Author: George Jimenez
*/
public class AvlTreeTest {
    /*
     * only root node created
     */
    @Test
    public void insertTest1(){
        AvlTree t = new AvlTree();
        t.insert(5);
        assert (t.root.left == null && t.root.right == null): "child created! (insertTest1)";
    }
    /*
     * at least a child node created
     */
    @Test
    public void insertTest2(){
        AvlTree t = new AvlTree();
        t.insert(5);
        assert (t.root.left != null || t.root.right != null): "no child created! (insertTest2)";
    }
    /*
     * two nodes exist
     */
    @Test
    public void insertTest3(){
        AvlTree t = new AvlTree();
        t.insert(5);
        t.insert(5);
        assert (t.size == 2): "more/less than 2 nodes! (insertTest3)";
    }
    /*
     * three nodes exist
     */
    @Test
    public void insertTest4(){
        AvlTree t = new AvlTree();
        t.insert(5);
        t.insert(3);
        t.insert(1);
        assert (t.root.element == 3): "more/less than 3 nodes! (insertTest4)";
    }
    /*
     * test max integer as parameter
     */
    @Test
    public void maxIntTest(){
        AvlTree t = new AvlTree();
        t.insert(Integer.MAX_VALUE);
        assert (t.root != null): "failed to create root node! (maxIntTest)";
        assert (t.root.element == Integer.MAX_VALUE): "node does not hold the value of MAX_VALUE! (maxIntTest)";
    }
    /*
     * max integer + 1 (overflow)
     */
    @Test
    public void maxOverflowTest(){
        AvlTree t = new AvlTree();
        t.insert(Integer.MAX_VALUE + 1);
        assert (t.root != null): "failed to create root node! (maxOverflowTest)";
        assert (t.root.element == Integer.MAX_VALUE + 1): "node does not hold the value of MAX_VALUE + 1! (maxOverflowTest)";
    }
    /*
     * test min integer as parameter
     */
    @Test
    public void minIntTest(){
        AvlTree t = new AvlTree();
        t.insert(Integer.MIN_VALUE);
        assert (t.root != null): "failed to create root node! (minIntTest)";
        assert (t.root.element == Integer.MIN_VALUE): "node does not hold the value of MIN_VALUE! (minIntTest)";
    }
    /*
     * min integer - 1 (overflow)
     */
    @Test
    public void minOverflowTest(){
        AvlTree t = new AvlTree();
        t.insert(Integer.MIN_VALUE - 1);
        assert (t.root != null): "failed to create root node! (minOverflowTest)";
        assert (t.root.element == Integer.MIN_VALUE - 1): "node does not hold the value of MIN_VALUE - 1! (minOverflowTest)";
    }
    /*
     * null value insert
     */
    @Test
    public void nullParamTest() {/* doesn't fail assertion, but fails at insert because of unpacking */
        AvlTree t = new AvlTree();
        Integer val = null;
        t.insert(val);
        assert (t.root != null): "failed to create root node! (nullParamTest)";
    }
    /*
     * Integer and Integer method usages with operations within the parameter
     */
    @Test
    public void integerInsertTest(){
        AvlTree t = new AvlTree();
        Integer i = 50;
        int x = Integer.bitCount(50);
        t.insert(i + x);
        t.insert(i);
        t.insert(x);
        assert (t.size == 3): "more/ less than 3 nodes! (integerInsertTest)";
    }
    /*
     * insert MAX INT amount of nodes
     */
    @Test
    public void aLotOfInsertsTest(){
        AvlTree t = new AvlTree();
        for (int i = 0; i < Integer.MAX_VALUE; i++){
            t.insert(1);
            assert (t.size == i + 1): String.format("did not add '%d' amount of nodes! (aLotOfInsertsTest for loop)", i + 1);
        }
        assert (t.size == Integer.MAX_VALUE): "did not create MAX_VALUE amount of nodes! (aLotOfInsertsTest)";
    }
    @Test
    public void main(){
        insertTest1();// insertTest2();
        insertTest3();
        insertTest4();
        maxIntTest();
        maxOverflowTest();
        minIntTest();
        minOverflowTest();// nullParamTest();
        integerInsertTest();
        aLotOfInsertsTest();
    }
}