package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HelpdeskService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Helpdesk> items = new ArrayList<>();
    private long seq = 0;

    public List<Helpdesk> findAll() {
        return items;
    }

    public Helpdesk create(String name) {
        Helpdesk item = new Helpdesk(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Helpdesk item) {
        System.out.println("created helpdesk " + item.getId());
    }
}
