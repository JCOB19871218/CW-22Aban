package controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Contact;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;
import service.ContactService;

public class ContactController implements Controller {
    private ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

        if("POST".equals(request.getMethod())){
            String username = request.getParameter("username");
            String phoneNumber = request.getParameter("phoneNumber");
            Contact contact =  Contact.builder().name(username).phoneNumber(phoneNumber).build();
            contactService.saveOrUpdate(contact);
            return new ModelAndView("helloContact");

        }
        else if ("GET".equals(request.getMethod())){
            return new ModelAndView("contacts");

        }


//        ModelAndView modelAndView = new ModelAndView("contacts");
//        modelAndView.addObject("");
//        return modelAndView;
        return  new ModelAndView("error");
    }
}
