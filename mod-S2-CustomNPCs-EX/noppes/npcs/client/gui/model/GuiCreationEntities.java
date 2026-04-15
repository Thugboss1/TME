// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.model;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.entity.NPCRendererHelper;
import net.minecraft.client.gui.GuiButton;
import java.util.Map;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNpcClassicPlayer;
import noppes.npcs.entity.EntityNpcAlex;
import noppes.npcs.entity.EntityNPC64x32;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import java.lang.reflect.Modifier;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import java.util.HashMap;
import noppes.npcs.client.gui.util.ICustomScrollListener;

public class GuiCreationEntities extends GuiCreationScreenInterface implements ICustomScrollListener
{
    public HashMap<String, Class<? extends EntityLivingBase>> data;
    private List<String> list;
    private GuiCustomScroll scroll;
    private boolean resetToSelected;
    
    public GuiCreationEntities(final EntityNPCInterface npc) {
        super(npc);
        this.data = new HashMap<String, Class<? extends EntityLivingBase>>();
        this.resetToSelected = true;
        for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
            final String name = ent.getName();
            final Class<? extends Entity> c = ent.getEntityClass();
            try {
                if (!EntityLiving.class.isAssignableFrom(c) || c.getConstructor(World.class) == null || Modifier.isAbstract(c.getModifiers()) || !(Minecraft.func_71410_x().func_175598_ae().func_78715_a((Class)c) instanceof RenderLivingBase)) {
                    continue;
                }
                final String s = name;
                if (s.toLowerCase().contains("customnpc")) {
                    continue;
                }
                this.data.put(name, c.asSubclass(EntityLivingBase.class));
            }
            catch (final SecurityException e) {
                e.printStackTrace();
            }
            catch (final NoSuchMethodException ex) {}
        }
        this.data.put("NPC 64x32", (Class<? extends EntityLivingBase>)EntityNPC64x32.class);
        this.data.put("NPC Alex Arms", (Class<? extends EntityLivingBase>)EntityNpcAlex.class);
        this.data.put("NPC Classic Player", (Class<? extends EntityLivingBase>)EntityNpcClassicPlayer.class);
        (this.list = new ArrayList<String>(this.data.keySet())).add("NPC");
        Collections.sort(this.list, String.CASE_INSENSITIVE_ORDER);
        this.active = 1;
        this.xOffset = 60;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addButton(new GuiNpcButton(10, this.guiLeft, this.guiTop + 46, 120, 20, "Reset To NPC"));
        if (this.scroll == null) {
            (this.scroll = new GuiCustomScroll(this, 0)).setUnsortedList(this.list);
        }
        this.scroll.guiLeft = this.guiLeft;
        this.scroll.guiTop = this.guiTop + 68;
        this.scroll.setSize(100, this.ySize - 96);
        String selected = "NPC";
        if (this.entity != null) {
            for (final Map.Entry<String, Class<? extends EntityLivingBase>> en : this.data.entrySet()) {
                if (en.getValue().toString().equals(this.entity.getClass().toString())) {
                    selected = en.getKey();
                }
            }
        }
        this.scroll.setSelected(selected);
        if (this.resetToSelected) {
            this.scroll.scrollTo(this.scroll.getSelected());
            this.resetToSelected = false;
        }
        this.addScroll(this.scroll);
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) {
        super.func_146284_a(btn);
        if (btn.field_146127_k == 10) {
            this.playerdata.setEntityClass(null);
            this.resetToSelected = true;
            this.func_73866_w_();
        }
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        this.playerdata.setEntityClass(this.data.get(scroll.getSelected()));
        final Entity entity = (Entity)this.playerdata.getEntity(this.npc);
        if (entity != null) {
            final RenderLivingBase render = (RenderLivingBase)this.field_146297_k.func_175598_ae().func_78715_a((Class)entity.getClass());
            if (!NPCRendererHelper.getTexture(render, entity).equals(TextureMap.field_174945_f.toString())) {
                this.npc.display.setSkinTexture(NPCRendererHelper.getTexture(render, entity));
            }
        }
        else {
            this.npc.display.setSkinTexture("customnpcs:textures/entity/humanmale/steve.png");
        }
        this.func_73866_w_();
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
    }
}
