package charlie.message.view.to;

import charlie.card.Hid;
import charlie.message.Message;

/**
 * A class that is used to pass the table the hand created from split
 * 
 * @author blossom
 */
public class SplitResponse extends Message{
    
    private final Hid origHid;
    private final Hid newHid;

    private static final long serialVersionUID = 1L;
    
    /**
     * Constructor
     * @param newHid New hid
     * @param origHid Old hid
     */
    public SplitResponse(Hid newHid, Hid origHid){
        this.newHid = (newHid != null) ? new Hid(newHid) : null;
        this.origHid = (origHid != null) ? new Hid(origHid) : null;
    }
    
    public Hid getNewHid(){
        return newHid == null ? null : new Hid(newHid);
    }
    
    public Hid getOrigHid(){
        return origHid == null ? null : new Hid(origHid);
    }
    
}