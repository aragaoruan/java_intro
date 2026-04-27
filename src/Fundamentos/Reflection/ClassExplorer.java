package Fundamentos.Reflection;

public class ClassExplorer {
	public static void explorer(Object obj) throws Exception {
		Class<?> clazz = obj.getClass();
		System.out.println("Class: " + clazz.getName());

		System.out.println("Fields:");
		for (var field : clazz.getDeclaredFields()) {
			System.out.println(" - " + field.getName() + " : " + field.getType().getSimpleName());
		}

		System.out.println("Methods:");
		for (var method : clazz.getDeclaredMethods()) {
			System.out.println(" - " + method.getName() + "()");
		}
	}
}
