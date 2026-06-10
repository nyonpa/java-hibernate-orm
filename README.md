program architecture:
    Configuration
        ↓
    SessionFactory (heavy, created once)
        ↓
    Session (lightweight, per request)
        ↓
    Transaction (for DB changes)
        ↓
    SQL generated automatically
        ↓
    Database

steps : 
    1 - import libraries
        import org.hibernate.*; 
        import org.hibernate.cfg.Configuration;
    
    2 - set up configuration        

        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(com.ORM.Student.class)
    
    3 - set up SessionFactory
        
        SessionFactory factory = config.buildSessionFactory()
    4 - set up Session from SessionFactory
        Session session = factory.openSession()

    5 - set up Transaction from Session
        Transaction transaction = session.createTransaction()

    6 - execute transactions.
        session : persist, get, update, delete, merge
        transaction.commit()

        session.close();
        factory.close() // only once per application.