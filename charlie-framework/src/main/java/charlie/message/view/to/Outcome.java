/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package charlie.message.view.to;

import charlie.card.Hid;
import charlie.message.Message;

/**
 * This is the base class for all outcomes.
 * @see charlie.message.view.from.Request
 * @author Ron Coleman
 */
abstract public class Outcome extends Message {
    private final Hid hid;

    private static final long serialVersionUID = 1L;
    
    public Outcome(Hid hid) {
        this.hid = (hid != null) ? new Hid(hid) : null;
    }

    public Hid getHid() {
        return hid == null ? null : new Hid(hid);
    }
}
