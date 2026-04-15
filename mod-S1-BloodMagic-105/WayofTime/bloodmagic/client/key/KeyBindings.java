// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.key;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import WayofTime.bloodmagic.network.KeyProcessor;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import WayofTime.bloodmagic.util.handler.event.ClientHandler;
import net.minecraftforge.client.settings.KeyConflictContext;
import java.util.Locale;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.IKeyConflictContext;

public enum KeyBindings
{
    OPEN_HOLDING((IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 35) {
        @SideOnly(Side.CLIENT)
        @Override
        public void handleKeybind() {
            final ItemStack itemStack = ClientHandler.minecraft.field_71439_g.func_184614_ca();
            if (itemStack.func_77973_b() instanceof IKeybindable) {
                BloodMagicPacketHandler.INSTANCE.sendToServer((IMessage)new KeyProcessor(this, false));
            }
        }
    }, 
    CYCLE_HOLDING_POS((IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.SHIFT, 13) {
        @SideOnly(Side.CLIENT)
        @Override
        public void handleKeybind() {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            if (player.func_184614_ca().func_77973_b() instanceof ItemSigilHolding) {
                ClientHandler.cycleSigil(player.func_184614_ca(), (EntityPlayer)player, -1);
            }
        }
    }, 
    CYCLE_HOLDING_NEG((IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.SHIFT, 12) {
        @SideOnly(Side.CLIENT)
        @Override
        public void handleKeybind() {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            if (player.func_184614_ca().func_77973_b() instanceof ItemSigilHolding) {
                ClientHandler.cycleSigil(player.func_184614_ca(), (EntityPlayer)player, 1);
            }
        }
    };
    
    private final IKeyConflictContext keyConflictContext;
    private final KeyModifier keyModifier;
    private final int keyCode;
    @SideOnly(Side.CLIENT)
    private KeyBinding key;
    
    private KeyBindings(final IKeyConflictContext keyConflictContext, final KeyModifier keyModifier, final int keyCode) {
        this.keyConflictContext = keyConflictContext;
        this.keyModifier = keyModifier;
        this.keyCode = keyCode;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void handleKeybind();
    
    public IKeyConflictContext getKeyConflictContext() {
        return this.keyConflictContext;
    }
    
    public KeyModifier getKeyModifier() {
        return this.keyModifier;
    }
    
    public int getKeyCode() {
        return this.keyCode;
    }
    
    @SideOnly(Side.CLIENT)
    public KeyBinding getKey() {
        if (this.key == null) {
            this.key = new KeyBindingBloodMagic(this);
        }
        return this.key;
    }
    
    @SideOnly(Side.CLIENT)
    public void setKey(final KeyBinding key) {
        this.key = key;
    }
    
    public String getDescription() {
        return "bloodmagic.keybind." + this.name().toLowerCase(Locale.ENGLISH);
    }
}
