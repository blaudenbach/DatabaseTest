package database.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Database {

	private static List<Map<Object, Object>> tables = new ArrayList<>();
	
	public Database() {
		super();
		initializeDatabse();
	}

	public static List<Map<Object, Object>> getTables() {
		return tables;
	}

	private static void initializeDatabse() {
		
	}
	
	public static void displayTableList() {
		for (Map<Object, Object> map : tables) {
			System.out.println(map);
		}
	}
	
	
}
