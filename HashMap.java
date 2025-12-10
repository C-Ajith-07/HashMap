package hashMap;

import java.util.ArrayList;

public class HashMap<K, V> {
	int capacity = 16;
	final float LOAD_FACTOR = 0.75f;
	Node<K, V>[] data;
	private int size = 0;

	public HashMap() {
		data = new Node[capacity];
	}

	// index -> position
	int index(K key) {
		return Math.abs(key.hashCode()) % capacity;
	}

	// resize the data budget
	void resize() {
		Node<K, V>[] old = data;
		capacity *= 2;
		data = (Node<K, V>[]) new Node[capacity];
		size = 0;

		for (Node<K, V> n : old) {
			while (n != null) {
				put(n.key, n.value); 
				n = n.next;
			}
		}
	}
	
	
	
	
//	=============================================================  put  ================================================================== 

	public V put(K key, V value) {

		if ((float) (size / capacity) >= LOAD_FACTOR) {
			resize();
		}

		int ind = index(key);
		Node<K, V> head = data[ind];

		// check if key exists -> update
		Node<K, V> curr = head;
		while (curr != null) {
			if (curr.key.equals(key)) {
				V oldValue = curr.value;
				curr.value = value;
				return oldValue;
			}
			curr = curr.next;
		}

		// Insert new node (head insert)
		Node<K, V> newNode = new Node<>(key, value);
		newNode.next = head;
		data[ind] = newNode;
		size++;
		return null;
	}
	
	

//	===============================================  putAll  ======================================================


	void putAll(HashMap<K, V> m) {
		for (Node<K, V> curr : m.data) {
			while (curr != null) {
				put(curr.key, curr.value);
				curr = curr.next;
			}
		}
	}



//	========================================    Entry Set  ===================================================


	public HashSet<Node<K, V>> entrySet() {
		HashSet<Node<K, V>> set = new HashSet<>();
		for (Node<K, V> curr : data) {
			while (curr != null) {
				set.add(curr);
				curr = curr.next;
			}
		}
		return set;
	}

//    ========================================   Remove ==================================
	V remove(K key) {
		int ind = index(key);
		Node<K, V> curr = data[ind];
		Node<K, V> prev = null;

		while (curr != null) {

			if (curr.key.equals(key)) {
				if (prev == null) {
					data[ind] = curr.next;
				} else {
					prev.next = curr.next;
				}

				size--;
				return curr.value;
			}

			prev = curr;
			curr = curr.next;
		}

		return null;
	}

	public boolean remove(K key, V value) {
		V keyValue = get(key);
		if (keyValue != null) {
			if (keyValue.equals(value)) {
				remove(key);
				return true;
			}
		}
		return false;
	}

//	===================================  put if Absent ==================================================================

	public V putIfAbsent(K key, V value) {
		if (!containsKey(key)) {
			return put(key, value);
		}
		return get(key);
	}

	// ===================================== get value by key   =================================================
	V get(K key) {
		int ind = index(key);
		Node<K, V> curr = data[ind];

		while (curr != null) {
			if (curr.key.equals(key)) {
				return curr.value;
			}
			curr = curr.next;
		}
		return null;
	}

//    =====================================  toString ============================================

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("{");
		boolean first = true;
		for (Node<K, V> curr : data) {
			while (curr != null) {
				if (!first)
					sb.append(", ");
				sb.append(curr);
				first = false;
				curr = curr.next;
			}
		}
		sb.append("}");
		return sb.toString();
	}

//	==============================================   size  ============================================

	public int size() {
		return size;
	}

//    ===========================================     containskey    =====================================================
	public boolean containsKey(K key) {
		for (Node<K, V> curr : data) {
			while (curr != null) {
				if (curr.key.equals(key)) {
					return true;
				}
				curr = curr.next;
			}
		}
		return false;
	}

//  ===========================================     containsvalue    =====================================================
	public boolean containsValue(V value) {
		for (Node<K, V> curr : data) {
			while (curr != null) {
				if (curr.value.equals(value)) {
					return true;
				}
				curr = curr.next;
			}
		}
		return false;
	}

//    =============================================  clear  ===========================================

	public boolean clear() {
		for (Node<K, V> curr : data) {
			while (curr != null) {
				remove(curr.key);
				curr = curr.next;
			}
		}
		return false;
	}

//	=============================================   key Set  ====================================================

	public HashSet<K> keySet() {
		HashSet<K> ks = new HashSet<>();
		for (Node<K, V> curr : data) {
			while (curr != null) {
				ks.add(curr.key);
				curr = curr.next;
			}
		}
		return ks;
	}

//	=============================================  values  ========================================================

	public ArrayList<V> values() {
		ArrayList<V> ks = new ArrayList<>();
		for (Node<K, V> curr : data) {
			while (curr != null) {
				ks.add(curr.value());
				curr = curr.next;
			}
		}
		return ks;
	}

//	============================================   replace Value   ======================================================

	public V replace(K key, V value) {
		if (containsKey(key)) {
			return put(key, value);
		}
		return null;
	}

	public boolean replace(K key, V oldValue, V value) {
		V keyValue = get(key);
		if (keyValue != null) {
			if (keyValue.equals(oldValue)) {
				V preValue = put(key, value);
				if (preValue != null) {
					return true;
				}
			}
		}
		return false;
	}

//	======================================================  clone  ============================================================
	public HashMap<K, V> clone() {
		HashMap<K, V> newMap = new HashMap<>();
		for (Node<K, V> curr : data) {
			while (curr != null) {
				newMap.put(curr.key, curr.value);
				curr = curr.next;
			}
		}
		return newMap;
	}

//	==========================================================  ------- Node ------ =============================================================== 
	public class Node<K, V> {
		private K key;
		private V value;
		Node<K, V> next = null;

		Node(K key, V value) {
			this.key = key;
			this.value = value;
		}

		public String toString() {
			return key + "=" + value;
		}

		public K key() {
			return key;

		}

		public V value() {
			return value;
		}

	}

}


