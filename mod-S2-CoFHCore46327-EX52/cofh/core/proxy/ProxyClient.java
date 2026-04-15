// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.proxy;

import cofh.core.util.RegistrySocial;
import cofh.core.gui.client.GuiFriendList;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;
import java.util.Locale;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IThreadListener;
import net.minecraft.world.World;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import cofh.core.key.IKeyBinding;
import cofh.core.key.KeyHandlerCore;
import cofh.core.key.KeyBindingItemMultiMode;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import cofh.core.render.CustomEffectRenderer;
import cofh.CoFHCore;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.core.render.ShaderHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.client.settings.KeyBinding;
import cofh.core.render.FontRendererCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClient extends Proxy
{
    public static FontRendererCore fontRenderer;
    public static final KeyBinding KEYBINDING_MULTIMODE;
    public static final KeyBinding KEYBINDING_AUGMENTS;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        MinecraftForge.EVENT_BUS.register((Object)EventHandlerClient.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)EventHandlerRender.INSTANCE);
        Minecraft.field_71444_a = null;
        ShaderHelper.initShaders();
    }
    
    @Override
    public void initialize(final FMLInitializationEvent event) {
        super.initialize(event);
        if (CoreProps.disableParticles) {
            CoFHCore.LOG.info("Replacing EffectRenderer - Particles have been disabled.");
            Minecraft.func_71410_x().field_71452_i = new CustomEffectRenderer();
        }
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        ProxyClient.fontRenderer = new FontRendererCore(Minecraft.func_71410_x().field_71474_y, new ResourceLocation("textures/font/ascii.png"), Minecraft.func_71410_x().field_71446_o, Minecraft.func_71410_x().field_71474_y.field_151455_aw);
        if (Minecraft.func_71410_x().field_71474_y.field_74363_ab != null) {
            ProxyClient.fontRenderer.func_78264_a(Minecraft.func_71410_x().func_152349_b());
            ProxyClient.fontRenderer.func_78275_b(Minecraft.func_71410_x().func_135016_M().func_135044_b());
        }
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)ProxyClient.fontRenderer);
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)EventHandlerRender.INSTANCE);
        ProxyClient.fontRenderer.initSpecialCharacters();
    }
    
    @Override
    public void registerKeyBinds() {
        super.registerKeyBinds();
        KeyHandlerCore.addClientKeyBind(KeyBindingItemMultiMode.INSTANCE);
        ClientRegistry.registerKeyBinding(ProxyClient.KEYBINDING_MULTIMODE);
    }
    
    @Override
    public int getKeyBind(final String key) {
        if (key.equalsIgnoreCase("cofh.multimode")) {
            return ProxyClient.KEYBINDING_MULTIMODE.func_151463_i();
        }
        if (key.equalsIgnoreCase("cofh.augment")) {}
        return -1;
    }
    
    @Override
    public void addIndexedChatMessage(final ITextComponent chat, final int index) {
        if (chat == null) {
            Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146242_c(index);
        }
        else {
            Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146234_a(chat, index);
        }
    }
    
    @Override
    public boolean isOp(final String playerName) {
        return true;
    }
    
    @Override
    public boolean isClient() {
        return true;
    }
    
    @Override
    public World getClientWorld() {
        return (World)Minecraft.func_71410_x().field_71441_e;
    }
    
    @Override
    public IThreadListener getClientListener() {
        return (IThreadListener)Minecraft.func_71410_x();
    }
    
    @Override
    public IThreadListener getServerListener() {
        return (IThreadListener)Minecraft.func_71410_x().func_71401_C();
    }
    
    @Override
    public EntityPlayer findPlayer(final String playerName) {
        for (final EntityPlayer player : FMLClientHandler.instance().getClient().field_71441_e.field_73010_i) {
            if (player.func_70005_c_().toLowerCase(Locale.US).equals(playerName.toLowerCase(Locale.US))) {
                return player;
            }
        }
        return null;
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public List<EntityPlayer> getPlayerList() {
        return new LinkedList<EntityPlayer>();
    }
    
    @Override
    public void updateFriendListGui() {
        if (Minecraft.func_71410_x().field_71462_r != null) {
            ((GuiFriendList)Minecraft.func_71410_x().field_71462_r).taFriendList.textLines = RegistrySocial.clientPlayerFriends;
        }
    }
    
    static {
        KEYBINDING_MULTIMODE = new KeyBinding("key.cofh.multimode", 47, "key.cofh.category");
        KEYBINDING_AUGMENTS = null;
    }
}
