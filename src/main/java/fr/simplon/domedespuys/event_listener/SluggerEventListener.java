package fr.simplon.domedespuys.event_listener;

import fr.simplon.domedespuys.entity.interfaces.ISlugger;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SluggerEventListener implements PreInsertEventListener, PreUpdateEventListener {
    public Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        Object entity = event.getEntity();

        if (entity instanceof ISlugger) {
            ISlugger sluggerEntity = (ISlugger) entity;

            sluggerEntity.setSlug(slugger.slugify(sluggerEntity.getFields()));
        }

        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        Object entity = event.getEntity();

        if (entity instanceof ISlugger) {
            ISlugger sluggerEntity = (ISlugger) entity;

            sluggerEntity.setSlug(slugger.slugify(sluggerEntity.getFields()));
        }

        return false;
    }
}
