package array;

public class Student {
private int id;
private String name;
private char sec;
public Student(int id, String name, char sec) {
	this.id = id;
	this.name = name;
	this.sec = sec;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public char getSec() {
	return sec;
}

public void setSec(char sec) {
	this.sec = sec;
}

@Override
public String toString() {

	return id+" "+name+" "+sec;
			
}

}
