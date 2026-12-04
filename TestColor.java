//rgb(200, 100, 255)
//false
//true
//rgb(250, 150, 255)
//rgb(225, 125, 225)
//#E17DFF
//True
//1. they both have the same address
//2. they have differenct address but have the same color
//3. .inverse returns a new color

public class TestColor {
    public static void main(String args[]) {
        for (int i = 0; i < 6; i++) {
            int red = 255 - i * 51;
            int blue = i * 51;

            RGBColor color = new RGBColor(red, 0, blue);
            System.out.println(color.toHex() + " " + color);
        }

        RGBColor c1 = new RGBColor(200, 100, 300);
        RGBColor c2 = c1;
        RGBColor c3 = new RGBColor(200, 100, 255);
        System.out.println(c1);
        System.out.println(c1 == c3);
        System.out.println(c1.equals(c3));
        c2.brighten(50);
        System.out.println(c1);
        RGBColor c4 = c1.mix(c3);
        System.out.println(c4);
        c4.inverse();
        System.out.println(c4.toHex());
        System.out.println(c1 == c2);
        
        RGBColor teal = new RGBColor(14, 91, 102);
        RGBColor amber = new RGBColor(155, 20, 88);
        RGBColor paper = new RGBColor (242, 243, 241);
        
        System.out.println(darkest(teal, amber, paper));
        System.out.println(darkest(teal, amber, paper));
    }

    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c) {
		if(a.brightness() < b.brightness() && a.brightness() < b.brightness()) {
			return a;
		} else if(b.brightness() < a.brightness() && b.brightness() < c.brightness()){
			return b;
		} else {
			return c;
		}
    }
}
