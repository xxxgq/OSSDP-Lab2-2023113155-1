import java.util.*;

/*
 * @Description
 * 
 * 比较版本号
 * 给你两个版本号 version1 和 version2 ，请你比较它们。
 * 版本号由一个或多个修订号组成，各修订号由一个 '.' 连接。每个修订号由 多位数字 组成，可能包含 前导零 。每个版本号至少包含一个字符。修订号从左到右编号，下标从 0 开始，最左边的修订号下标为 0 ，下一个修订号下标为 1 ，以此类推。例如，2.5.33 和 0.1 都是有效的版本号。
 * 比较版本号时，请按从左到右的顺序依次比较它们的修订号。比较修订号时，只需比较 忽略任何前导零后的整数值 。也就是说，修订号 1 和修订号 001 相等 。如果版本号没有指定某个下标处的修订号，则该修订号视为 0 。例如，版本 1.0 小于版本 1.1 ，因为它们下标为 0 的修订号相同，而下标为 1 的修订号分别为 0 和 1 ，0 < 1 。
 * 返回规则如下：
 * 如果 version1 > version2 返回 1，
 *  如果 version1 < version2 返回 -1，
 * 除此之外返回 0。
 */
public class Solution15 {
    
    /**
     * 无参构造函数 - 可以省略，Java会默认提供
     */
    public Solution15() {
        // 可以删除这个空构造函数
    }

    /**
     * 比较两个版本号
     * 算法思路：按"."分割版本号，逐个比较每个修订号
     * 时间复杂度：O(n)，空间复杂度：O(n)
     * 
     * @param version1 第一个版本号字符串
     * @param version2 第二个版本号字符串
     * @return 如果version1 > version2返回1，version1 < version2返回-1，否则返回0
     */
    public int compareVersion(String version1, String version2) {
        // 输入验证
        if (version1 == null && version2 == null) return 0;
        if (version1 == null) return -1;
        if (version2 == null) return 1;
        
        // 使用正则表达式分割版本号，注意转义字符
        String[] parts1 = version1.split("\\.");
        String[] parts2 = version2.split("\\.");

        int maxLength = Math.max(parts1.length, parts2.length);
        
        for (int i = 0; i < maxLength; i++) {
            // 获取当前修订号，如果超出数组长度则默认为0
            int num1 = getVersionPart(parts1, i);
            int num2 = getVersionPart(parts2, i);
            
            // 比较当前修订号
            if (num1 != num2) {
                return num1 > num2 ? 1 : -1;
            }
        }
        
        // 所有修订号都相等
        return 0;
    }

    /**
     * 安全地解析版本号的某一部分
     * 优化建议：提取为独立方法，提高代码可读性和可维护性
     * 
     * @param parts 版本号分割后的数组
     * @param index 当前索引
     * @return 解析后的整数值，解析失败返回0
     */
    private int getVersionPart(String[] parts, int index) {
        if (index < parts.length) {
            try {
                // 直接解析整数会自动忽略前导零
                return Integer.parseInt(parts[index]);
            } catch (NumberFormatException e) {
                // 处理非数字情况，如"1.2a.3"中的"2a"
                System.err.println("警告：版本号包含非数字字符: " + parts[index]);
                return 0;
            }
        }
        return 0;  // 超出数组长度，返回默认值0
    }

    /**
     * 测试用例
     * 建议：添加更全面的测试用例
     */
    public static void main(String[] args) {
        Solution15 solution = new Solution15();
        
        // 基本测试用例
        System.out.println(solution.compareVersion("1.01", "1.001"));  // 0
        System.out.println(solution.compareVersion("1.0", "1.0.0"));   // 0
        System.out.println(solution.compareVersion("0.1", "1.1"));     // -1
        
        // 边界测试用例
        System.out.println(solution.compareVersion("1.0.1", "1.0"));   // 1
        System.out.println(solution.compareVersion("1.0", "1.0.1"));   // -1
        System.out.println(solution.compareVersion("1.2.3", "1.2.3")); // 0
    }
}
