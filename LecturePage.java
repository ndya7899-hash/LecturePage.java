
abstract class PageBase {
    protected int pageNum;
    protected String title;

    public PageBase(int pageNum, String title) {
        this.pageNum = pageNum;
        this.title = title;
    }
    public abstract void display();
}


class Page1 extends PageBase {
    public Page1() { super(1, "課程資訊"); }
    public void display() { System.out.println("P1: " + title + " - 黃祥睿老師"); }
}

class Page2 extends PageBase {
    public Page2() { super(2, "機率定義"); }
    public void display() { System.out.println("P2: " + title + " - P(A) = 我要的/全部的"); }
}

class Page3 extends PageBase {
    public Page3() { super(3, "樣本空間"); }
    public void display() { System.out.println("P3: " + title + " - S: 所有可能結果的集合"); }
}

class Page4 extends PageBase {
    public Page4() { super(4, "事件"); }
    public void display() { System.out.println("P4: " + title + " - A: 我們關心的事件"); }
}

class Page5 extends PageBase {
    public Page5() { super(5, "基本公式"); }
    public void display() { System.out.println("P5: " + title + " - P(A) = n(A)/n(S)"); }
}

class Page6 extends PageBase {
    public Page6() { super(6, "補事件"); }
    public void display() { System.out.println("P6: " + title + " - P(A^C) = 1 - P(A)"); }
}

class Page7 extends PageBase {
    public Page7() { super(7, "聯集 (OR)"); }
    public void display() { System.out.println("P7: " + title + " - P(A∪B) = P(A)+P(B)-P(A∩B)"); }
}

class Page8 extends PageBase {
    public Page8() { super(8, "交集 (AND)"); }
    public void display() { System.out.println("P8: " + title + " - P(A∩B) = P(A)P(B|A)"); }
}

class Page9 extends PageBase {
    public Page9() { super(9, "條件機率"); }
    public void display() { System.out.println("P9: " + title + " - P(A|B) = P(A∩B)/P(B)"); }
}

class Page10 extends PageBase {
    public Page10() { super(10, "獨立事件"); }
    public void display() { System.out.println("P10: " + title + " - P(A∩B) = P(A)P(B)"); }
}

class Page11 extends PageBase {
    public Page11() { super(11, "貝氏定理"); }
    public void display() { System.out.println("P11: " + title + " - 用已知結果反推原因"); }
}

class Page12 extends PageBase {
    public Page12() { super(12, "全機率公式"); }
    public void display() { System.out.println("P12: " + title + " - P(A) = Σ P(A|Bi)P(Bi)"); }
}

class Page13 extends PageBase {
    public Page13() { super(13, "學校案例"); }
    public void display() { System.out.println("P13: " + title + " - P(建中) = J / N"); }
}

class Page14 extends PageBase {
    public Page14() { super(14, "互斥應用"); }
    public void display() { System.out.println("P14: " + title + " - P(建中∪北一女) = (J+B)/N"); }
}

public class LecturePage {
    public static void main(String[] args) {
        System.out.println("=== 澎科大資工系：Java 作業執行中 ===\n");

        PageBase[] pages = {
            new Page1(), new Page2(), new Page3(), new Page4(),
            new Page5(), new Page6(), new Page7(), new Page8(),
            new Page9(), new Page10(), new Page11(), new Page12(),
            new Page13(), new Page14()
        };

        for (PageBase p : pages) {
            p.display();
        }
    }
}