package exam;
import com.Student.*;

public class kk extends Student {
	public static void main (String args[]) {
		Student s1 = new Student("Vivek", "AI", 78, 29);
		kk s2 = new kk();
		System.out.println("The name of the student is " + s2.Name);
	}
}

