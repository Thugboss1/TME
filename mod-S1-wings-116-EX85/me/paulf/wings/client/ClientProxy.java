// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import me.paulf.wings.client.apparatus.FlightApparatusViews;
import me.paulf.wings.client.apparatus.WingForm;
import net.minecraft.util.ResourceLocation;
import me.paulf.wings.client.flight.Animator;
import java.util.function.Supplier;
import me.paulf.wings.util.CapabilityProviders;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import me.paulf.wings.server.net.serverbound.MessageControlFlying;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import me.paulf.wings.client.renderer.LayerWings;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBiped;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import java.util.stream.Stream;
import me.paulf.wings.server.item.WingsItems;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.server.flight.Flight;
import me.paulf.wings.server.flight.Flights;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import me.paulf.wings.util.KeyInputListener;
import net.minecraftforge.common.MinecraftForge;
import me.paulf.wings.client.apparatus.FlightApparatusView;
import net.minecraftforge.common.capabilities.Capability;
import me.paulf.wings.util.SimpleStorage;
import me.paulf.wings.client.flight.FlightView;
import net.minecraftforge.common.capabilities.CapabilityManager;
import me.paulf.wings.client.model.ModelWingsInsectoid;
import me.paulf.wings.client.model.ModelWingsAvian;
import me.paulf.wings.client.flight.AnimatorInsectoid;
import me.paulf.wings.client.flight.AnimatorAvian;
import me.paulf.wings.client.model.ModelWings;
import me.paulf.wings.Proxy;

public final class ClientProxy extends Proxy
{
    private final ModelWings<AnimatorAvian> avianWings;
    private final ModelWings<AnimatorInsectoid> insectoidWings;
    
    public ClientProxy() {
        this.avianWings = new ModelWingsAvian();
        this.insectoidWings = new ModelWingsInsectoid();
    }
    
    @Override
    public void preinit() {
        super.preinit();
        CapabilityManager.INSTANCE.register((Class)FlightView.class, (Capability.IStorage)SimpleStorage.ofVoid(), () -> {
            throw new UnsupportedOperationException();
        });
        CapabilityManager.INSTANCE.register((Class)FlightApparatusView.class, (Capability.IStorage)SimpleStorage.ofVoid(), () -> {
            throw new UnsupportedOperationException();
        });
        MinecraftForge.EVENT_BUS.register((Object)KeyInputListener.builder().category("key.categories.wings").key("key.wings.fly", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 19).onPress(() -> {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            final Flight flight = Flights.get(player);
            if (flight != null && flight.canFly(player)) {
                flight.toggleIsFlying(Flight.PlayerSet.ofOthers());
            }
        }).build());
    }
    
    @Override
    protected void init() {
        super.init();
        final Minecraft mc = Minecraft.func_71410_x();
        final ItemColors colors = mc.getItemColors();
        colors.func_186730_a((stack, pass) -> (pass == 0) ? 10164013 : 16777215, new Item[] { WingsItems.BAT_BLOOD });
        final RenderManager manager = mc.func_175598_ae();
        Stream.concat((Stream<?>)manager.getSkinMap().values().stream(), (Stream<?>)manager.field_78729_o.values().stream()).filter(RenderLivingBase.class::isInstance).map((Function<? super Object, ?>)RenderLivingBase.class::cast).filter(render -> render.func_177087_b() instanceof ModelBiped).forEach(render -> {
            final ModelRenderer body = ((ModelBiped)render.func_177087_b()).field_78115_e;
            render.func_177094_a((LayerRenderer)new LayerWings((RenderLivingBase<?>)render, (player, scale) -> {
                if (player.func_70093_af()) {
                    GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
                }
                body.func_78794_c(scale);
            }));
        });
    }
    
    @Override
    public void addFlightListeners(final EntityPlayer player, final Flight flight) {
        super.addFlightListeners(player, flight);
        if (player.func_175144_cb()) {
            final Flight.Notifier notifier = Flight.Notifier.of(() -> {}, p -> {}, () -> this.network.sendToServer((IMessage)new MessageControlFlying(flight.isFlying())));
            flight.registerSyncListener(players -> players.notify(notifier));
        }
    }
    
    @Override
    public Consumer<CapabilityProviders.CompositeBuilder> createAvianWings(final String name) {
        return this.createWings(name, AnimatorAvian::new, this.avianWings);
    }
    
    @Override
    public Consumer<CapabilityProviders.CompositeBuilder> createInsectoidWings(final String name) {
        return this.createWings(name, AnimatorInsectoid::new, this.insectoidWings);
    }
    
    private <A extends Animator> Consumer<CapabilityProviders.CompositeBuilder> createWings(final String name, final Supplier<A> animator, final ModelWings<A> model) {
        final WingForm<A> form = WingForm.of(animator, model, new ResourceLocation("wings", String.format("textures/entity/wings/%s.png", name)));
        return builder -> builder.add(FlightApparatusViews.providerBuilder(FlightApparatusViews.create(form)).build());
    }
}
