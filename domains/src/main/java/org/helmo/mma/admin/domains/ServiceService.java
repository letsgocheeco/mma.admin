package org.helmo.mma.admin.domains;

import java.util.List;

public class ServiceService {

    private final ServiceReader serviceReader;
    private List<Service> services;

    public ServiceService(ServiceReader serviceReader) {
        this.serviceReader = serviceReader;
        this.services = serviceReader.read();
    }

    public List<Service> getServices() {
        return services;
    }

    public String getServiceDescription(int id) {
        for (Service service : services) {
            if (service.id() == id) {
                return service.description();
            }
        }
        return null;
    }
}
