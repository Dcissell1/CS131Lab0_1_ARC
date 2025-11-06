public class FirstList<E>
{    

	private final int DEFAULT_SIZE=10;
       	private int currentItem=0;
       	private E ar[];
  	@SuppressWarnings("unchecked")
    	public FirstList()
    	{        
		// arList=new E[DEFAULT_SIZE];   //causes a compile error                                        				   		// because T is cast to object                                        				  	 // later if we cast object to whatever T is,
				   // say a string,
                                                                    	    	// we have a runtime error                                        				 		 // We could use a java collection like ArrayList for this.                                                                                             		
		ar=(E[]) new Object[DEFAULT_SIZE]; //Do it this way. Cast Object to type T[]
          	  } 

	  @SuppressWarnings("unchecked")
	    public FirstList(int length)
	    {
		       // ar=new E[length]; //causes a compile error
		       ar=(E[]) new Object[length];
                      }

 //Students complete the class. Start with a setter called addItem    //Write code to add an item to the end of the array   
 //New Methods Follow
	  /*** The FirstList class implements a generic array.
	  *@param  Item to add to the end of the list
	  *
      */

    /*** 
    doubles the size of the array
    */	  
    public void doubleListSize(){
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Object[ar.length * 2];
        for (int i = 0; i < currentItem; i++){
            temp[i] = ar[i];
        }
        ar = temp;
    }
    /*
    adds an item to the end of the array 
    if the array is full it will double the size then add it
    @param item the item to add to the list
    */
    public void addItem(E item) {
        if(currentItem == ar.length) {
            doubleListSize();
        }
        ar[currentItem] = item;
        currentItem++;
    }
    /*
    Adds item to a specific index in the list
    Shifts all elements after down one
    @param item the item to add to the list
    */
    public void addItem(E item, int index) {
        if(currentItem == ar.length){
            doubleListSize();
        }
        for (int i = currentItem - 1; i >= index; i--){
            ar[i+1] = ar[i];
        }
        ar[index] = item;
        currentItem++;
    }
    /*
    Deletes an item at the specified index and shifts all elements after up one
    @param index the position of the item to delete
    */
    public void deleteItem(int index) {
        for( int i = index; i < currentItem - 1; i++) {
            ar[i] = ar[i + 1];
        }
        currentItem--;
    }
    /*
    returns the number of items currently in the last
    @returns the number of items in the list
    */
    public int getLength() {
        return ar.length;
    }
    /*
    Returns the item at the specified index
    @param index the position of the item to retrieve
    @return the item at the specified index
    */
    public E getItem(int index) {
        return ar[index];
    }
}
