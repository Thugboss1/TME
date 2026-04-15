// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.client.core.ModKeys;
import net.minecraft.client.settings.KeyBinding;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import de.teamlapen.lib.lib.client.gui.GuiPieMenu;

@SideOnly(Side.CLIENT)
public class GuiSelectAction extends GuiPieMenu<IAction>
{
    private static final int ICON_TEXTURE_WIDTH = 256;
    private static final int ICON_TEXTURE_HEIGHT = 80;
    private static final ResourceLocation defaultIcons;
    private IActionHandler actionHandler;
    private IAction fakeAction;
    
    public GuiSelectAction() {
        super(256, 80, 2298478591L, "selectAction");
        this.fakeAction = new DefaultVampireAction((ResourceLocation)null) {
            public boolean activate(final IVampirePlayer vampire) {
                return true;
            }
            
            public int getCooldown() {
                return 0;
            }
            
            public int getMinU() {
                return 16;
            }
            
            public int getMinV() {
                return 0;
            }
            
            public String getUnlocalizedName() {
                return "action.vampirism.cancel";
            }
            
            @Override
            public boolean isEnabled() {
                return true;
            }
        };
    }
    
    @Override
    protected void afterIconDraw(final IAction p, final int x, final int y) {
        if (p == this.fakeAction) {
            return;
        }
        final float active = this.actionHandler.getPercentageForAction(p);
        if (active > 0.0f) {
            final float h = active * 16.0f;
            this.func_73733_a(x, (int)(y + h), x + 16, y + 16, -572465152, -1998528512);
        }
        else if (active < 0.0f) {
            final float h = (1.0f + active) * 16.0f;
            this.func_73733_a(x, (int)(y + h), x + 16, y + 16, -2012344818, -301068786);
        }
    }
    
    @Override
    protected ResourceLocation getIconLoc(final IAction item) {
        return (item.getIconLoc() == null) ? GuiSelectAction.defaultIcons : item.getIconLoc();
    }
    
    @Override
    protected KeyBinding getMenuKeyBinding() {
        return ModKeys.getKeyBinding(ModKeys.KEY.ACTION);
    }
    
    @Override
    protected int getMinU(final IAction item) {
        return item.getMinU();
    }
    
    @Override
    protected int getMinV(final IAction item) {
        return item.getMinV();
    }
    
    @Override
    protected String getUnlocalizedName(final IAction item) {
        return item.getUnlocalizedName();
    }
    
    @Override
    protected void onElementSelected(final IAction action) {
        if (action != this.fakeAction) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("ta", "" + action.getRegistryName().toString()));
        }
    }
    
    @Override
    protected void onGuiInit() {
        final IFactionPlayer player = FactionPlayerHandler.get((EntityPlayer)this.field_146297_k.field_71439_g).getCurrentFactionPlayer();
        if (player != null) {
            this.actionHandler = player.getActionHandler();
            this.elements.addAll(this.actionHandler.getAvailableActions());
            this.elements.add((T)this.fakeAction);
        }
    }
    
    static {
        defaultIcons = new ResourceLocation("vampirism:textures/gui/actions.png");
    }
}
