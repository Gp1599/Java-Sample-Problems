import org.junit.Test;
import org.junit.Assert;

public class JavaSampleProblem1Tests {

    @Test
    public void test1(){
        String input = "";
        Assert.assertEquals("", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test2(){
        String input = "ab";
        Assert.assertEquals("", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test3(){
        String input = "aba";
        Assert.assertEquals("aba", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test4(){
        String input = "steaka";
        Assert.assertEquals("aka", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test5(){
        String input = "popsicle";
        Assert.assertEquals("pop", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test6(){
        String input = "catar";
        Assert.assertEquals("ata", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test7(){
        String input = "speeding";
        Assert.assertEquals("ee", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test8(){
        String input = "bratiggitah";
        Assert.assertEquals("atiggita", JavaSampleProblem1.longestPalindromSubstring(input));
    }

    @Test
    public void test9(){
        String input = "trunching";
        Assert.assertEquals("", JavaSampleProblem1.longestPalindromSubstring(input));
    }
}