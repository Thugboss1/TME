// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import mekanism.common.network.PacketFreeRunnerData;
import mekanism.common.item.ItemFreeRunners;
import mekanism.common.network.PacketScubaTankData;
import mekanism.common.item.ItemScubaTank;
import mekanism.client.sound.SoundHandler;
import mekanism.common.MekanismSounds;
import mekanism.common.network.PacketJetpackData;
import mekanism.common.item.ItemJetpack;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.common.network.PacketFlamethrowerData;
import mekanism.common.item.ItemFlamethrower;
import mekanism.common.item.ItemWalkieTalkie;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.item.ItemBlockMachine;
import mekanism.common.item.ItemElectricBow;
import net.minecraft.util.text.ITextComponent;
import mekanism.common.util.LangUtils;
import mekanism.common.util.TextComponentGroup;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import java.util.List;
import mekanism.common.network.PacketItemStack;
import java.util.Collections;
import net.minecraft.util.EnumHand;
import mekanism.common.Mekanism;
import mekanism.common.item.ItemConfigurator;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MekanismKeyHandler extends MekKeyHandler
{
    public static final String keybindCategory = "Mekanism";
    public static KeyBinding modeSwitchKey;
    public static KeyBinding armorModeSwitchKey;
    public static KeyBinding freeRunnerModeSwitchKey;
    public static KeyBinding voiceKey;
    public static KeyBinding sneakKey;
    public static KeyBinding jumpKey;
    private static Builder BINDINGS;
    
    public MekanismKeyHandler() {
        super(MekanismKeyHandler.BINDINGS);
        ClientRegistry.registerKeyBinding(MekanismKeyHandler.modeSwitchKey);
        ClientRegistry.registerKeyBinding(MekanismKeyHandler.armorModeSwitchKey);
        ClientRegistry.registerKeyBinding(MekanismKeyHandler.freeRunnerModeSwitchKey);
        ClientRegistry.registerKeyBinding(MekanismKeyHandler.voiceKey);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onTick(final InputEvent event) {
        this.keyTick();
    }
    
    @Override
    public void keyDown(final KeyBinding kb, final boolean isRepeat) {
        if (kb == MekanismKeyHandler.modeSwitchKey) {
            final EntityPlayer player = (EntityPlayer)FMLClientHandler.instance().getClient().field_71439_g;
            final ItemStack toolStack = player.field_71071_by.func_70448_g();
            final Item item = toolStack.func_77973_b();
            if (player.func_70093_af() && item instanceof ItemConfigurator) {
                final ItemConfigurator configurator = (ItemConfigurator)item;
                ItemConfigurator.ConfiguratorMode configuratorMode = configurator.getState(toolStack);
                final int toSet = (configuratorMode.ordinal() + 1) % ItemConfigurator.ConfiguratorMode.values().length;
                configuratorMode = ItemConfigurator.ConfiguratorMode.values()[toSet];
                configurator.setState(toolStack, configuratorMode);
                Mekanism.packetHandler.sendToServer((IMessage)new PacketItemStack.ItemStackMessage(EnumHand.MAIN_HAND, (List<Object>)Collections.singletonList(toSet)));
                player.func_145747_a((ITextComponent)new TextComponentGroup(TextFormatting.GRAY).string("[Mekanism]", TextFormatting.DARK_BLUE).string(" ").translation("mekanism.tooltip.configureState", LangUtils.withColor(configuratorMode.getNameComponent(), configuratorMode.getColor().textFormatting)));
            }
            else if (player.func_70093_af() && item instanceof ItemElectricBow) {
                final ItemElectricBow bow = (ItemElectricBow)item;
                final boolean newBowState = !bow.getFireState(toolStack);
                bow.setFireState(toolStack, newBowState);
                Mekanism.packetHandler.sendToServer((IMessage)new PacketItemStack.ItemStackMessage(EnumHand.MAIN_HAND, (List<Object>)Collections.singletonList(newBowState)));
                player.func_145747_a((ITextComponent)new TextComponentGroup(TextFormatting.GRAY).string("[Mekanism]", TextFormatting.DARK_BLUE).string(" ").translation("mekanism.tooltip.fireMode", LangUtils.onOffColoured(newBowState)));
            }
            else if (player.func_70093_af() && item instanceof ItemBlockMachine) {
                final ItemBlockMachine machine = (ItemBlockMachine)item;
                if (BlockStateMachine.MachineType.get(toolStack) == BlockStateMachine.MachineType.FLUID_TANK) {
                    final boolean newBucketMode = !machine.getBucketMode(toolStack);
                    machine.setBucketMode(toolStack, newBucketMode);
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketItemStack.ItemStackMessage(EnumHand.MAIN_HAND, (List<Object>)Collections.singletonList(machine.getBucketMode(toolStack))));
                    player.func_145747_a((ITextComponent)new TextComponentGroup(TextFormatting.GRAY).string("[Mekanism]", TextFormatting.DARK_BLUE).string(" ").translation("mekanism.tooltip.portableTank.bucketMode", LangUtils.onOffColoured(newBucketMode)));
                }
            }
            else if (player.func_70093_af() && item instanceof ItemWalkieTalkie) {
                final ItemWalkieTalkie wt = (ItemWalkieTalkie)item;
                if (wt.getOn(toolStack)) {
                    int newChan = wt.getChannel(toolStack) + 1;
                    if (newChan == 9) {
                        newChan = 1;
                    }
                    wt.setChannel(toolStack, newChan);
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketItemStack.ItemStackMessage(EnumHand.MAIN_HAND, (List<Object>)Collections.singletonList(newChan)));
                }
            }
            else if (player.func_70093_af() && item instanceof ItemFlamethrower) {
                final ItemFlamethrower flamethrower = (ItemFlamethrower)item;
                flamethrower.incrementMode(toolStack);
                Mekanism.packetHandler.sendToServer((IMessage)PacketFlamethrowerData.FlamethrowerDataMessage.MODE_CHANGE(EnumHand.MAIN_HAND));
                player.func_145747_a((ITextComponent)new TextComponentGroup(TextFormatting.GRAY).string("[Mekanism]", TextFormatting.DARK_BLUE).string(" ").translation("mekanism.tooltip.flamethrower.modeBump", flamethrower.getMode(toolStack).getTextComponent()));
            }
        }
        else if (kb == MekanismKeyHandler.armorModeSwitchKey) {
            final EntityPlayer player = (EntityPlayer)FMLClientHandler.instance().getClient().field_71439_g;
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            final Item chestItem = chestStack.func_77973_b();
            if (chestItem instanceof ItemJetpack) {
                final ItemJetpack jetpack = (ItemJetpack)chestItem;
                if (player.func_70093_af()) {
                    jetpack.setMode(chestStack, ItemJetpack.JetpackMode.DISABLED);
                }
                else {
                    jetpack.incrementMode(chestStack);
                }
                Mekanism.packetHandler.sendToServer((IMessage)PacketJetpackData.JetpackDataMessage.MODE_CHANGE(player.func_70093_af()));
                SoundHandler.playSound(MekanismSounds.HYDRAULIC);
            }
            else if (chestItem instanceof ItemScubaTank) {
                final ItemScubaTank scubaTank = (ItemScubaTank)chestItem;
                scubaTank.toggleFlowing(chestStack);
                Mekanism.packetHandler.sendToServer((IMessage)PacketScubaTankData.ScubaTankDataMessage.MODE_CHANGE(false));
                SoundHandler.playSound(MekanismSounds.HYDRAULIC);
            }
        }
        else if (kb == MekanismKeyHandler.freeRunnerModeSwitchKey) {
            final EntityPlayer player = (EntityPlayer)FMLClientHandler.instance().getClient().field_71439_g;
            final ItemStack feetStack = player.func_184582_a(EntityEquipmentSlot.FEET);
            final Item feetItem = feetStack.func_77973_b();
            if (feetItem instanceof ItemFreeRunners) {
                final ItemFreeRunners freeRunners = (ItemFreeRunners)feetItem;
                if (player.func_70093_af()) {
                    freeRunners.setMode(feetStack, ItemFreeRunners.FreeRunnerMode.DISABLED);
                }
                else {
                    freeRunners.incrementMode(feetStack);
                }
                Mekanism.packetHandler.sendToServer((IMessage)new PacketFreeRunnerData.FreeRunnerDataMessage(PacketFreeRunnerData.FreeRunnerPacket.MODE, null, player.func_70093_af()));
                SoundHandler.playSound(MekanismSounds.HYDRAULIC);
            }
        }
    }
    
    @Override
    public void keyUp(final KeyBinding kb) {
    }
    
    static {
        MekanismKeyHandler.modeSwitchKey = new KeyBinding("mekanism.key.mode", 50, "Mekanism");
        MekanismKeyHandler.armorModeSwitchKey = new KeyBinding("mekanism.key.armorMode", 34, "Mekanism");
        MekanismKeyHandler.freeRunnerModeSwitchKey = new KeyBinding("mekanism.key.feetMode", 35, "Mekanism");
        MekanismKeyHandler.voiceKey = new KeyBinding("mekanism.key.voice", 22, "Mekanism");
        MekanismKeyHandler.sneakKey = Minecraft.func_71410_x().field_71474_y.field_74311_E;
        MekanismKeyHandler.jumpKey = Minecraft.func_71410_x().field_71474_y.field_74314_A;
        MekanismKeyHandler.BINDINGS = new Builder().addBinding(MekanismKeyHandler.modeSwitchKey, false).addBinding(MekanismKeyHandler.armorModeSwitchKey, false).addBinding(MekanismKeyHandler.freeRunnerModeSwitchKey, false).addBinding(MekanismKeyHandler.voiceKey, true);
    }
}
