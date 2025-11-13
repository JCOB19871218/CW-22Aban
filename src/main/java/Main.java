//import model.Contact;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
//import service.impl.ContactServiceImpl;
//
//public class Main {
//    public static void main(String[] args) {
//        Contact contact =  Contact.builder().name("Ali").phoneNumber("0912000000000").build();
//        ApplicationContext context =  new ClassPathXmlApplicationContext("WEB-INF/dispatcher.xml");
//        ContactServiceImpl contactService = (ContactServiceImpl) context.getBean("contactService");
//        //or :  context.getBean("contactService",ContactServiceImpl.class);
//
//        System.out.println("Save or update");
//        contactService.saveOrUpdate(contact);
//
//
//    }
//}
