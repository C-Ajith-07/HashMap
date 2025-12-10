package hashMap;

import java.util.Set;

//import hashMap.HashMap.Node;

public class Student {
	public static void main(String[] args) {
		HashMap<String,String> map = new HashMap<>();
		map.put("A", "kumar");
		map.put("a", "kumar");
		map.put("a","ajith");
		System.out.println(map.get("a"));
		System.out.println(map.size());
//		System.out.println(map.remove("A"));
		System.out.println("hi : "+map);
		System.out.println(map.containsKey("a"));
		System.out.println("line number 14 : "+map.containsValue("kumar"));
//		map.clear();
		System.out.println("line number 16 : "+map);

		HashMap<String,String> map1 = new HashMap<>();
		map1.put("At", "kumar");
		map1.put("ai", "kumar");
		map1.put("aj","ajith");
		
		map.putAll(map1);
		System.out.println("line number 28 : "+map);
		System.out.println(map1.putIfAbsent("aji", "val"));
		
		System.out.println("line number 31 : "+map1.keySet());
		
		HashSet<String> keySet=map1.keySet();
		for(String key:keySet) {
			System.out.println(key);
		}
		
		HashSet<HashMap<String, String>.Node<String, String>> val = map.entrySet();
		for(HashMap<String, String>.Node<String, String> value:val) {
			System.out.println(value.key()+" : "+value.value());
		}
		System.out.println(map.values());
		
		HashMap<String,String> newMap = map.clone();
		System.out.println("Line number 45 : "+newMap);

//		System.out.println(map.get("a"));
		
		
	}
}
