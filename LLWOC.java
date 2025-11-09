class LLWOC{
    Node head;

    public static class Node{
        int data;
        Node next;

        public Node(int d){
            this.data=d;
            this.next=null;
        }
    }

    public static LLWOC insertLL(LLWOC list,int d){
        Node new_node=new Node(d);
        new_node.next=null;
        if(list.head==null){
            list.head=new_node;
        }else{
            Node last=list.head;
            while(last.next!=null){
                last=last.next;
            }
            last.next=new_node;
        }
        return list;
    }

    public static void printLL(LLWOC list){
        Node curr_node=list.head;

        while(curr_node!=null){
            System.out.print(curr_node.data+" ");
            curr_node=curr_node.next;
        }
        System.out.println();
    }

    public static LLWOC deleteKey(LLWOC list,int key){
        Node curr_node=list.head,prev=null;

        if(curr_node!=null && curr_node.data==key){
            list.head=curr_node.next;
            System.out.println(key+" is found and deleted.");
        }

        while(curr_node!=null && curr_node.data!=key){
            prev=curr_node;
            curr_node=curr_node.next;
        }
        if(curr_node!=null){
            prev.next=curr_node.next;
            System.out.println(key+" is found and deleted.");
        }
        if(curr_node==null){
            System.out.print(key+" is not found.");
        }
        return list;
    }

    public static LLWOC deleteAtPosition(LLWOC list,int Pos){
        Node curr_node=list.head,prev=null;

        if(Pos==0 && curr_node!=null){
            list.head=curr_node.next;
            System.out.println(Pos+" postion is found and deleted.");
        }
        int counter=0;
        while(Pos!=0 && curr_node!=null){
            if(counter==Pos){
                prev.next=curr_node.next;
                System.out.println(Pos+" position is found and added");
                break;
            }else{
                prev=curr_node;
                curr_node=curr_node.next;
                counter++;
            }
        }
        if(curr_node==null){
            System.out.println(Pos+" this posion is not there.");
        }
        return list;
    }

    public static LLWOC insertAtPos(LLWOC list,int pos,int d){
        Node new_node=new Node(d);

        if(pos==0){
            new_node.next=list.head;
            list.head=new_node;
            System.out.print("At Postion "+pos+" element "+d+" is added.");
            return list;
        }

        Node curr_node=list.head;
        int counter=0;
        while(curr_node!=null && counter<pos-1){
            curr_node=curr_node.next;
            counter++;
        }

        if(curr_node==null){
            System.out.println("Index is not found");
        }else{
            new_node.next=list.head;
            list.head=new_node;
            System.out.println("At Postion "+pos+" element "+d+" is added.");
            return list;
        }
        return list;
    }
    public static void main(String[] args){
        LLWOC list=new LLWOC();

        list.insertLL(list,10);
        list.insertLL(list,20);
        list.insertLL(list,30);
        list.insertLL(list,40);
        list.insertLL(list,50);

        list.printLL(list);

        list.deleteKey(list,20);

        list.printLL(list);

        LLWOC.deleteAtPosition(list, 1);

        list.printLL(list);

        LLWOC.insertAtPos(list, 2,60);

        LLWOC.printLL(list);

    }
}