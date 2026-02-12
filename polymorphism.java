class animal{
    public void animalsound(){
        System.out.println("The animal makes a sound");
    }
}
class pig extends animal{
    public void animalsound(){
         System.out.println("The pig says: wee wee");
    }
}
class cat extends animal{
    public void animalsound(){
         System.out.println("The dog says: meow meow");
    }
}

class Main {
  public static void main(String[] args) {
    animal myAnimal = new animal();  // Create a Animal object
    animal myPig = new pig();  // Create a Pig object
    animal mycat = new cat();  // Create a Dog object
    myAnimal.animalsound();
    myPig.animalsound();
    mycat.animalsound();
  }
}