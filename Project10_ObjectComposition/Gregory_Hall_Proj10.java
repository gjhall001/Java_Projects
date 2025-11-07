/*
Program name: Project_10 (Chapter 10 - Object Oriented Thinking)
Author: Gregory Hall
Date created: 04-25-2025
Program description: Implementation of a new String and StringBuilder class.
 */
public class Gregory_Hall_Proj10 {
    public static void main(String[] args) {
        
        MyString2 test1 = new MyString2("2025S CSCI231 VA - Object Oriented Programming");
        System.out.println("===================== MyString2 Tests =====================");
        System.out.println("constructor test: MyString2 test1 = new MyString2(\"2025S CSCI231 VA - Object Oriented Programming\")");
        System.out.println("Test result = " + test1.getMyString2() + "\n");

        System.out.println("compare method test using: test1.compare(\"2025S CSCI231 VA - Object Oriented Programming\")");
        System.out.println("Test result = " + test1.compare("2025S CSCI231 VA - Object Oriented Programming"));
        System.out.println("compare method test using: test1.compare(\"2025S This is a test\")");
        System.out.println("Test result = " + test1.compare("2025S This is a test") + "\n");        
        
        MyString2 test2 = new MyString2("2025S CSCI231 VA - Object Oriented Programming");
        System.out.println("substring method test using: test2.getMyString2().substring(4)");
        System.out.println("Test result = " + test2.getMyString2().substring(4) + "\n");
        
        System.out.println("toUpperCase method test using: test1.getMyString2().toUpperCase()");
        System.out.println("Test result = " + test1.getMyString2().toUpperCase() + "\n");
        
        System.out.println("toChars method test using: test2.toChars()");
        char[] charArr = test2.toChars();
        for (char ch : charArr) {
            System.out.print(ch);
        }
        
        System.out.println("\n\nvalueOf static method test using: MyString2.valueOf(true).getMyString2()");
        System.out.println("Test result = " + MyString2.valueOf(true).getMyString2());
        System.out.println("valueOf static method test using: MyString2.valueOf(false).getMyString2()");
        System.out.println("Test result = " + MyString2.valueOf(false).getMyString2());
        System.out.println("===================== End of MyString2 Tests =====================\n");
        System.out.println("===================== MyStringBuilder1 Tests ====================="); 
        
        MyStringBuilder1 sbTest1 = new MyStringBuilder1("Welcome to ");
        System.out.println("constructor test: MyStringBuilder1 sbTest1 = new MyStringBuilder1(\"Welcome to \")");
        System.out.println("Test result = " + sbTest1.getMyStringBuilder1() + "\n");
 
        System.out.println("append method test using: sbTest1 = sbTest1.append(new MyStringBuilder1(\"2025S CSCI231 VA - Object Oriented Programming\"))");
        sbTest1 = sbTest1.append(new MyStringBuilder1("2025S CSCI231 VA - Object Oriented Programming"));
        
        System.out.println("Test result = " + sbTest1.getMyStringBuilder1() + "\n");
        
        sbTest1 = sbTest1.append(123456);
        System.out.println("append method test using: sbTest1 = sbTest1.append.(123456)");        
        System.out.println("Test result = " + sbTest1.getMyStringBuilder1() + "\n");
        
        System.out.println("length method test using: sbTest1.length()");
        System.out.println("Test result = " + sbTest1.length() + "\n");

        System.out.println("charAt method test using: sbTest1.charAt(9)");
        System.out.println("Test result = " + sbTest1.charAt(9) + "\n");
        
        System.out.println("toLowerCase method test using: sbTest1.getMyStringBuilder1().toLowerCase()");
        System.out.println("Test result = " +  sbTest1.getMyStringBuilder1().toLowerCase() + "\n");
        System.out.println("substring method test using: sbTest1.substring(24, 55)");
        System.out.println("Test result = " +  sbTest1.getMyStringBuilder1().substring(24, 55) + "\n");
        System.out.println("toString method test using: sbTest1.toString()");
        System.out.println("Test result = " +  sbTest1.toString());   
        System.out.println("===================== End of Tests =====================");
    }
}

class MyString2 {
    private String s;
    
    public MyString2(String s) {
        this.s = s;
    }
    
    public String getMyString2() {
        return s;
    }
    
    public int compare(String s) {
        int smallestIndex = this.s.length();
        if (this.s.length() > s.length()) {
            smallestIndex = s.length();
        }        
        boolean sameLength = (this.s.length() == s.length()) ? true : false;
        int i;
        if (sameLength) {
            for (i = 0; i < smallestIndex; i++) {
                if (this.s.charAt(i) != s.charAt(i)) {
                    return this.s.charAt(i) - s.charAt(i);
                }                
            }
        } else {
            for (i = 0; i < smallestIndex; i++) {
                if (this.s.charAt(i) != s.charAt(i)) {
                    return this.s.charAt(i) - s.charAt(i);
                }                
            }            
        }
        
        boolean matches = true;
        for (i = 0; i < smallestIndex; i++) {
            if (this.s.charAt(i) != s.charAt(i)) {
                matches = false;
                //index = i;
            }
        }
        
        if (matches) {
            return this.s.length() - s.length();
        }
        
        return this.s.charAt(i-1) - s.charAt(i-1);
    }
    
    public MyString2 substring(int begin) {
        //MyString2 temp = new MyString2(s.substring(begin));
        //String text = s.substring(begin);
        return new MyString2(s.substring(begin));
    }
    
    public MyString2 toUpperCase() {
        return new MyString2(s.toUpperCase());
    }
    
    public char[] toChars() {
        return s.toCharArray();
    }
    
    public static MyString2 valueOf(boolean b) {
        if (b) {
            return new MyString2("true");
        }
        else {
            return new MyString2("false");
        }
    }
}

class MyStringBuilder1 {
    private String s;
    
    public MyStringBuilder1(String s) {
        this.s = s;
    }
    
    public String getMyStringBuilder1() {
        return s;
    }
    
    public MyStringBuilder1 append(MyStringBuilder1 s) {
        this.s = this.s + s.getMyStringBuilder1();
        return this;
    }
    
    public MyStringBuilder1 append(int i) {
        this.s = this.s + Integer.toString(i);
        return this;
    }
    
    public int length() {
        return s.length();
    }
    
    public char charAt(int index) {
        return s.charAt(index);
    }
    
    public MyStringBuilder1 toLowerCase() {
        this.s = this.s.toLowerCase();
        return this;
    }
    
    public MyStringBuilder1 substring(int begin, int end) {
        this.s = this.s.substring(begin, end);
        return this;
    }
    
    public String toString() {
        return this.s;
    }
}