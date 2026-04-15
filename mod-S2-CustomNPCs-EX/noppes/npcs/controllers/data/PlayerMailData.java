// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;

public class PlayerMailData
{
    public ArrayList<PlayerMail> playermail;
    
    public PlayerMailData() {
        this.playermail = new ArrayList<PlayerMail>();
    }
    
    public void loadNBTData(final NBTTagCompound compound) {
        final ArrayList<PlayerMail> newmail = new ArrayList<PlayerMail>();
        final NBTTagList list = compound.func_150295_c("MailData", 10);
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final PlayerMail mail = new PlayerMail();
            mail.readNBT(list.func_150305_b(i));
            newmail.add(mail);
        }
        this.playermail = newmail;
    }
    
    public NBTTagCompound saveNBTData(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final PlayerMail mail : this.playermail) {
            list.func_74742_a((NBTBase)mail.writeNBT());
        }
        compound.func_74782_a("MailData", (NBTBase)list);
        return compound;
    }
    
    public boolean hasMail() {
        for (final PlayerMail mail : this.playermail) {
            if (!mail.beenRead) {
                return true;
            }
        }
        return false;
    }
}
