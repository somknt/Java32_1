
public class Teacher {
	
	void changeScore(int i) {
		i = 100;
		System.out.println("メソッド内でのscore:" + i);
	}
	
	
	void rename(Student s) {
		s.name = "花子";
		System.out.println("メソッド内でのname:" + s.name);
	}
}
