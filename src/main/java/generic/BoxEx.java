package generic;

class Apple{}

public class BoxEx {

	public static void main(String[] args) {
		
		Box<String> box = new Box<String>(); //<데이터타입>
		box.set("홍길동");
		String name = box.get();
		System.out.println(name);
		
		Box<Apple> box2 = new Box<Apple>();
		box2.set(new Apple());
		Apple apple = (Apple) box2.get();
	}

}
