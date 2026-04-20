package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Instagram_gettagname_logo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		/*d.get("https://www.instagram.com/");
		String tagname = d.findElement(By.xpath("(//div[@class='html-div xdj266r xat24cr xexx8yu xyri2b x18d9i69 x1c1uobl x6s0dn4 x78zum5 xl56j7k x1e0frkt xf0ucvx xx2axb6'])[1]")).getTagName();
        System.out.println(tagname);
        Thread.sleep(3000);
        d.quit();*/
		d.get("https://www.amazon.in/");
		String tagname = d.findElement(By.id("nav-logo-sprites")).getTagName();
        System.out.println(tagname);
        Thread.sleep(3000);
        d.quit();
	}

}
