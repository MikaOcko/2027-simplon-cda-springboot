package fr.simplon.domedespuys.event_listener;

import fr.simplon.domedespuys.entity.interfaces.ISlugger;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SluggerEventListener implements PreInsertEventListener, PreUpdateEventListener {
    public Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        /*
        Object entity = event.getEntity();

        if (entity instanceof ISlugger) {
            ISlugger sluggerEntity = (ISlugger) entity;

            sluggerEntity.setSlug(slugger.slugify(sluggerEntity.getFields()));
        }
        */

        handleSlug(event.getEntity(), event.getState(), event.getPersister());

        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        /*
        Object entity = event.getEntity();

        if (entity instanceof ISlugger) {
            ISlugger sluggerEntity = (ISlugger) entity;

            sluggerEntity.setSlug(slugger.slugify(sluggerEntity.getFields()));
        }
        */

        handleSlug(event.getEntity(), event.getState(), event.getPersister());
        return false;
    }

    private void handleSlug(Object object, Object[] state, EntityPersister persister) {
        if (object instanceof ISlugger entity) {
            String slug = slugger.slugify(entity.getFields());
            entity.setSlug(slug);
            String[] propertyNames = persister.getPropertyNames();
            // INSERT INTO brand (label, logo, slug) => persister.getPropertyNames : les colonnes nécessaires pour l'INSERT
            // VALUES (state[0], state[1], state[2]) => state : les valeurs des colonnes
            for (int i = 0; i < propertyNames.length; i++) {
                if ("slug".equals(propertyNames[i])) {
                    state[i] = slug;
                    break;
                }
            }
        }
    }
}
