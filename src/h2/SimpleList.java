package h2;

public class SimpleList {
	public Node head;
	
	public SimpleList() {
		head = new Node(Integer.MIN_VALUE);
		head.next = null;
	}
	
	public Node getFirst() {
		return head.next;
		
	}
	
	public Node getLast() {
		Node wert = head.next;
		
		if (wert == null) {
			return null;
		}
		
		while (wert.next != null) {
			wert = wert.next;
		}
		
		return wert;
	}
	
	public void append(int newValue) {
		Node newEnd = new Node(newValue);
		
		if (head.next == null) {
			head.next = newEnd;
			return;
		}
		
		Node last = getLast();
		last.next = newEnd;
	}
	
	public Node findFirst (int value) {
		Node wert = head.next;
		
		while (wert != null) {
			if (wert.value == value) {
				return wert;
			}
			wert = wert.next;
		}
		
		return null;
		
	}
	
	public boolean insertAfter (int preValue, int newValue) {
		Node wert = findFirst(preValue);
		
		if (wert == null) {
			return false;
		}
		
		Node temp = new Node(newValue);
		temp.next = wert.next;
		wert.next = temp;
		
		return true;
	}
	
	public boolean delete (int value) {
		Node vorher = head;
        Node wert = head.next;
        
        while (wert != null) {
            if (wert.value == value) {
                vorher.next = wert.next; 
                return true;
            }

            vorher = wert;
            wert = wert.next;
        }

        return false; 
	}
}
