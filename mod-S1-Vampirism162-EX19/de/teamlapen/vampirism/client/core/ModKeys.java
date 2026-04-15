// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.player.vampire.actions.VampireActions;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.common.MinecraftForge;
import de.teamlapen.vampirism.VampirismMod;
import javax.annotation.Nonnull;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModKeys
{
    private static final String CATEGORY = "keys.vampirism.category";
    private static final String SUCK_BLOOD = "keys.vampirism.suck";
    private static final String TOGGLE_ACTIONS = "keys.vampirism.action";
    private static final String SELECT_SKILLS = "keys.vampirism.select_skills";
    private static final String SWITCH_VISION = "keys.vampirism.vision";
    private static final String BLOOD_POTION_CRAFTING = "keys.vampirism.blood_potion_crafting";
    private static final String ACTIVATE_ACTION1 = "keys.vampirism.action1";
    private static final String ACTIVATE_ACTION2 = "keys.vampirism.action2";
    private static KeyBinding SUCK;
    private static KeyBinding ACTION;
    private static KeyBinding SKILL;
    private static KeyBinding VISION;
    private static KeyBinding BLOOD_POTION;
    private static KeyBinding ACTION1;
    private static KeyBinding ACTION2;
    private boolean suckKeyDown;
    
    @Nonnull
    public static KeyBinding getKeyBinding(@Nonnull final KEY key) {
        assert key != null;
        switch (key) {
            case SUCK: {
                return ModKeys.SUCK;
            }
            case ACTION: {
                return ModKeys.ACTION;
            }
            case SKILL: {
                return ModKeys.SKILL;
            }
            case VISION: {
                return ModKeys.VISION;
            }
            case BLOOD_POTION: {
                return ModKeys.BLOOD_POTION;
            }
            case ACTION1: {
                return ModKeys.ACTION1;
            }
            case ACTION2: {
                return ModKeys.ACTION2;
            }
            default: {
                VampirismMod.log.e("ModKeys", "Keybinding %s does not exist", key);
                return ModKeys.ACTION;
            }
        }
    }
    
    public static void register() {
        MinecraftForge.EVENT_BUS.register((Object)new ModKeys());
        ClientRegistry.registerKeyBinding(ModKeys.ACTION);
        ClientRegistry.registerKeyBinding(ModKeys.SUCK);
        ClientRegistry.registerKeyBinding(ModKeys.SKILL);
        ClientRegistry.registerKeyBinding(ModKeys.VISION);
        ClientRegistry.registerKeyBinding(ModKeys.BLOOD_POTION);
        ClientRegistry.registerKeyBinding(ModKeys.ACTION1);
        ClientRegistry.registerKeyBinding(ModKeys.ACTION2);
    }
    
    private ModKeys() {
        this.suckKeyDown = false;
    }
    
    @SubscribeEvent
    public void handleInputEvent(final InputEvent event) {
        final KEY keyPressed = this.getPressedKeyBinding();
        if (!this.suckKeyDown && keyPressed == KEY.SUCK) {
            final RayTraceResult mouseOver = Minecraft.func_71410_x().field_71476_x;
            this.suckKeyDown = true;
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            if (mouseOver != null && !player.func_175149_v() && FactionPlayerHandler.get(player).isInFaction(VReference.VAMPIRE_FACTION) && !VampirePlayer.get(player).getActionHandler().isActionActive(VampireActions.bat)) {
                if (mouseOver.field_72308_g != null) {
                    VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("sb", "" + mouseOver.field_72308_g.func_145782_y()));
                }
                else if (mouseOver.field_72313_a == RayTraceResult.Type.BLOCK) {
                    final BlockPos pos = mouseOver.func_178782_a();
                    VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("db", "" + pos.func_177958_n() + ":" + pos.func_177956_o() + ":" + pos.func_177952_p()));
                }
                else {
                    VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("sb", "-1"));
                }
            }
        }
        else if (keyPressed == KEY.ACTION) {
            final EntityPlayer player2 = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            if (FactionPlayerHandler.get(player2).getCurrentFaction() != null) {
                player2.openGui((Object)VampirismMod.instance, 0, player2.func_130014_f_(), player2.func_180425_c().func_177958_n(), player2.func_180425_c().func_177956_o(), player2.func_180425_c().func_177952_p());
            }
        }
        else if (keyPressed == KEY.SKILL) {
            final EntityPlayer player2 = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            if (FactionPlayerHandler.get(player2).getCurrentFaction() != null) {
                player2.openGui((Object)VampirismMod.instance, 1, player2.func_130014_f_(), player2.func_180425_c().func_177958_n(), player2.func_180425_c().func_177956_o(), player2.func_180425_c().func_177952_p());
            }
        }
        else if (keyPressed == KEY.VISION) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("vvt", ""));
        }
        else if (keyPressed == KEY.BLOOD_POTION) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("ob", ""));
        }
        else if (keyPressed == KEY.ACTION1) {
            final FactionPlayerHandler factionHandler = FactionPlayerHandler.get((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
            this.toggleBoundAction(factionHandler.getCurrentFactionPlayer(), factionHandler.getBoundAction1());
        }
        else if (keyPressed == KEY.ACTION2) {
            final FactionPlayerHandler factionHandler = FactionPlayerHandler.get((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
            this.toggleBoundAction(factionHandler.getCurrentFactionPlayer(), factionHandler.getBoundAction2());
        }
        if (this.suckKeyDown && !GameSettings.func_100015_a(ModKeys.SUCK)) {
            this.suckKeyDown = false;
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("esb", ""));
        }
    }
    
    private KEY getPressedKeyBinding() {
        if (ModKeys.SUCK.func_151468_f()) {
            return KEY.SUCK;
        }
        if (ModKeys.ACTION.func_151468_f()) {
            return KEY.ACTION;
        }
        if (ModKeys.SKILL.func_151468_f()) {
            return KEY.SKILL;
        }
        if (ModKeys.VISION.func_151468_f()) {
            return KEY.VISION;
        }
        if (ModKeys.BLOOD_POTION.func_151468_f()) {
            return KEY.BLOOD_POTION;
        }
        if (ModKeys.ACTION1.func_151468_f()) {
            return KEY.ACTION1;
        }
        if (ModKeys.ACTION2.func_151468_f()) {
            return KEY.ACTION2;
        }
        return KEY.UNKNOWN;
    }
    
    private void toggleBoundAction(@Nullable final IFactionPlayer player, @Nullable final ResourceLocation key) {
        if (player != null) {
            if (key == null) {
                player.getRepresentingPlayer().func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.action.not_bound", new Object[] { "/vampirism bind-action" }), true);
            }
            else {
                final IAction action = (IAction)VampirismAPI.actionManager().getRegistry().getValue(key);
                if (action == null) {
                    VampirismMod.log.i("ModKeys", "Bound action %s not found", key);
                }
                else if (!action.getFaction().equals(player.getFaction())) {
                    player.getRepresentingPlayer().func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.action.only_faction", new Object[] { UtilLib.translate(action.getFaction().getUnlocalizedName()) }), true);
                }
                else {
                    VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("ta", "" + key));
                }
            }
        }
    }
    
    static {
        ModKeys.SUCK = new KeyBinding("keys.vampirism.suck", (IKeyConflictContext)KeyConflictContext.IN_GAME, 47, "keys.vampirism.category");
        ModKeys.ACTION = new KeyBinding("keys.vampirism.action", 19, "keys.vampirism.category");
        ModKeys.SKILL = new KeyBinding("keys.vampirism.select_skills", 25, "keys.vampirism.category");
        ModKeys.VISION = new KeyBinding("keys.vampirism.vision", (IKeyConflictContext)KeyConflictContext.IN_GAME, 49, "keys.vampirism.category");
        ModKeys.BLOOD_POTION = new KeyBinding("keys.vampirism.blood_potion_crafting", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.CONTROL, 48, "keys.vampirism.category");
        ModKeys.ACTION1 = new KeyBinding("keys.vampirism.action1", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.ALT, 2, "keys.vampirism.category");
        ModKeys.ACTION2 = new KeyBinding("keys.vampirism.action2", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.ALT, 3, "keys.vampirism.category");
    }
    
    public enum KEY
    {
        SUCK, 
        UNKNOWN, 
        ACTION, 
        SKILL, 
        VISION, 
        BLOOD_POTION, 
        ACTION1, 
        ACTION2;
    }
}
