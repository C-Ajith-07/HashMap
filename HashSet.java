//import hashMap.HashSet.Node;

package hashMap;

import java.util.Iterator;


class HashSet<K> implements Iterable<K> {
	private int size = 0;
	private int capacity = 16;
	private final float LOAD_FACTOR = 0.75f;
	Node<K>[] data;

	public HashSet() {
		data = new Node[capacity];
	}

	public HashSet(int capacity) {
		if (capacity <= 0) {
			throw new NullPointerException();
		}
		this.capacity = capacity;
		data = new Node[capacity];
	}

//	==========================================================  ------- Node ------ =============================================================== 
	public class Node<K> {
		private K key;
		Node<K> next = null;

		Node(K key) {
			this.key = key;
		}

		public String toString() {
			return key + "";
		}

		public K key() {
			return key;

		}

	}

	// index -> possition
	int index(K key) {
		return Math.abs(key.hashCode()) % capacity;
	}

	// resize the data buget
	void resize() {
		Node<K>[] old = data;
		capacity *= 2;
		data = (Node<K>[]) new Node[capacity];
		size = 0;

		for (Node<K> n : old) {
			while (n != null) {
				add(n.key); // reinsert
				n = n.next;
			}
		}
	}

//	 ==================== add =============================
	public K add(K key) {

		if ((float) (size / capacity) >= LOAD_FACTOR) {
			resize();
		}

		int ind = index(key);
		Node<K> head = data[ind];

		// check if key exists -> update
		Node<K> curr = head;
		while (curr != null) {
			if (curr.key.equals(key)) {
				return key;
			}
			curr = curr.next;
		}

		// Insert new node (head insert)
		Node<K> newNode = new Node<>(key);
		newNode.next = head;
		data[ind] = newNode;
		size++;
		return null;
	}

	
//	======================================================= -------   iterator   -----  ===================================================
	@Override
	public Iterator<K> iterator() {
		return new Iterator() {
			int ind=0;
			Node<K> currentNode = null;
			@Override
			public boolean hasNext() {
				while(currentNode == null && ind<data.length) {
					currentNode = data[ind++];
				}
				return currentNode!=null;
			}

			@Override
			public K next() {
				K key = currentNode.key();
				currentNode = currentNode.next;
				return key;
			}
			
		};
		
		
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("{");
		boolean first = true;
		for (Node<K> curr : data) {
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

}