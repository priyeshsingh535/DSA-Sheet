public class MemoryManagement {
    public static void main(String[] args) {
        int primitiveVariable=2;
        Person personObj = new Person();
        String stringLiteral="21";
        MemoryManagement memObj= new MemoryManagement();
        memObj.memoryManagementTest(personObj);
    }
    private void memoryManagementTest(Person personObj)
    {
        Person personObj1=personObj;
        String stringLiteral2="21";
        String strObj=new String("21");

    }
}
