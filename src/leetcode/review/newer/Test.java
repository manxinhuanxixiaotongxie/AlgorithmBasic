package leetcode.review.newer;

public class Test {
    static void main() {
        // 改造前的代码：
        String nacosValueExpr = "jdbc.password=${pwd}";
        String newValue = "midea$2023";
// 下面这行会直接抛出 java.lang.IllegalArgumentException: Illegal group reference
// 因为正则引擎把 $2 当成了第二个捕获组，但根本不存在！
        nacosValueExpr.replaceAll("\\$\\{pwd\\}", newValue);

    }
}
