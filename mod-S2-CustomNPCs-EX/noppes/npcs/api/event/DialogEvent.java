// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.handler.data.IDialogOption;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.api.entity.ICustomNpc;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.handler.data.IDialog;

public class DialogEvent extends NpcEvent
{
    public final IDialog dialog;
    public final IPlayer player;
    
    public DialogEvent(final ICustomNpc npc, final EntityPlayer player, final IDialog dialog) {
        super(npc);
        this.dialog = dialog;
        this.player = (IPlayer)NpcAPI.Instance().getIEntity((Entity)player);
    }
    
    @Cancelable
    public static class OpenEvent extends DialogEvent
    {
        public OpenEvent(final ICustomNpc npc, final EntityPlayer player, final IDialog dialog) {
            super(npc, player, dialog);
        }
    }
    
    public static class CloseEvent extends DialogEvent
    {
        public CloseEvent(final ICustomNpc npc, final EntityPlayer player, final IDialog dialog) {
            super(npc, player, dialog);
        }
    }
    
    @Cancelable
    public static class OptionEvent extends DialogEvent
    {
        public final IDialogOption option;
        
        public OptionEvent(final ICustomNpc npc, final EntityPlayer player, final IDialog dialog, final IDialogOption option) {
            super(npc, player, dialog);
            this.option = option;
        }
    }
}
