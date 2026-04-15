// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.select;

import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcButton;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import java.util.Iterator;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.client.resources.DefaultResourcePack;
import noppes.npcs.CustomNpcs;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.io.File;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.LegacyV2Adapter;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.FallbackResourceManager;
import java.util.HashSet;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.util.text.translation.I18n;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.List;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import noppes.npcs.client.gui.util.SubGuiInterface;

public class GuiTextureSelection extends SubGuiInterface implements ICustomScrollListener
{
    private String up;
    private GuiCustomScroll scrollCategories;
    private GuiCustomScroll scrollQuests;
    private String location;
    private String selectedDomain;
    public ResourceLocation selectedResource;
    private HashMap<String, List<TextureData>> domains;
    private HashMap<String, TextureData> textures;
    
    public GuiTextureSelection(final EntityNPCInterface npc, final String texture) {
        this.up = "..<" + I18n.func_74838_a("gui.up") + ">..";
        this.location = "";
        this.domains = new HashMap<String, List<TextureData>>();
        this.textures = new HashMap<String, TextureData>();
        this.npc = npc;
        this.drawDefaultBackground = false;
        this.title = "";
        this.setBackground("menubg.png");
        this.xSize = 366;
        this.ySize = 226;
        final SimpleReloadableResourceManager simplemanager = (SimpleReloadableResourceManager)Minecraft.func_71410_x().func_110442_L();
        final Map<String, FallbackResourceManager> map = (Map<String, FallbackResourceManager>)ObfuscationReflectionHelper.getPrivateValue((Class)SimpleReloadableResourceManager.class, (Object)simplemanager, 2);
        final HashSet<String> set = new HashSet<String>();
        for (final String name : map.keySet()) {
            final FallbackResourceManager manager = map.get(name);
            final List<IResourcePack> list = (List<IResourcePack>)ObfuscationReflectionHelper.getPrivateValue((Class)FallbackResourceManager.class, (Object)manager, 1);
            for (IResourcePack pack : list) {
                if (pack instanceof LegacyV2Adapter) {
                    pack = (IResourcePack)ObfuscationReflectionHelper.getPrivateValue((Class)LegacyV2Adapter.class, (Object)pack, 0);
                }
                if (pack instanceof AbstractResourcePack) {
                    final AbstractResourcePack p = (AbstractResourcePack)pack;
                    final File file = p.field_110597_b;
                    if (file == null) {
                        continue;
                    }
                    set.add(file.getAbsolutePath());
                }
            }
        }
        for (final String file2 : set) {
            final File f = new File(file2);
            if (f.isDirectory()) {
                this.checkFolder(new File(f, "assets"), f.getAbsolutePath().length());
            }
            else {
                this.progressFile(f);
            }
        }
        for (final ModContainer mod : Loader.instance().getModList()) {
            if (mod.getSource().exists()) {
                this.progressFile(mod.getSource());
            }
        }
        final ResourcePackRepository repos = Minecraft.func_71410_x().func_110438_M();
        repos.func_110611_a();
        final List<ResourcePackRepository.Entry> list2 = repos.func_110613_c();
        if (repos.func_148530_e() != null) {
            final AbstractResourcePack p2 = (AbstractResourcePack)repos.func_148530_e();
            final File file3 = p2.field_110597_b;
            if (file3 != null) {
                this.progressFile(file3);
            }
        }
        for (final ResourcePackRepository.Entry entry : list2) {
            final File file4 = new File(repos.func_110612_e(), entry.func_110515_d());
            if (file4.exists()) {
                this.progressFile(file4);
            }
        }
        this.checkFolder(new File(CustomNpcs.Dir, "assets"), CustomNpcs.Dir.getAbsolutePath().length());
        URL url = DefaultResourcePack.class.getResource("/");
        if (url != null) {
            final File f2 = this.decodeFile(url.getFile());
            if (f2.isDirectory()) {
                this.checkFolder(new File(f2, "assets"), url.getFile().length());
            }
            else {
                this.progressFile(f2);
            }
        }
        url = CraftingManager.class.getResource("/assets/.mcassetsroot");
        if (url != null) {
            final File f2 = this.decodeFile(url.getFile());
            if (f2.isDirectory()) {
                this.checkFolder(new File(f2, "assets"), url.getFile().length());
            }
            else {
                this.progressFile(f2);
            }
        }
        if (texture != null && !texture.isEmpty()) {
            this.selectedResource = new ResourceLocation(texture);
            this.selectedDomain = this.selectedResource.func_110624_b();
            if (!this.domains.containsKey(this.selectedDomain)) {
                this.selectedDomain = null;
            }
            final int i = this.selectedResource.func_110623_a().lastIndexOf(47);
            this.location = this.selectedResource.func_110623_a().substring(0, i + 1);
            if (this.location.startsWith("textures/")) {
                this.location = this.location.substring(9);
            }
        }
    }
    
    private File decodeFile(String url) {
        if (url.startsWith("file:")) {
            url = url.substring(5);
        }
        url = url.replace('/', File.separatorChar);
        final int i = url.indexOf(33);
        if (i > 0) {
            url = url.substring(0, i);
        }
        try {
            url = URLDecoder.decode(url, StandardCharsets.UTF_8.name());
        }
        catch (final UnsupportedEncodingException ex) {}
        return new File(url);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.selectedDomain != null) {
            this.title = this.selectedDomain + ":" + this.location;
        }
        else {
            this.title = "";
        }
        this.addButton(new GuiNpcButton(2, this.guiLeft + 264, this.guiTop + 170, 90, 20, "gui.done"));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 264, this.guiTop + 190, 90, 20, "gui.cancel"));
        if (this.scrollCategories == null) {
            (this.scrollCategories = new GuiCustomScroll(this, 0)).setSize(120, 200);
        }
        if (this.selectedDomain == null) {
            this.scrollCategories.setList(Lists.newArrayList((Iterable)this.domains.keySet()));
            if (this.selectedDomain != null) {
                this.scrollCategories.setSelected(this.selectedDomain);
            }
        }
        else {
            final List<String> list = new ArrayList<String>();
            list.add(this.up);
            final List<TextureData> data = this.domains.get(this.selectedDomain);
            for (final TextureData td : data) {
                if (this.location.isEmpty() || (td.path.startsWith(this.location) && !td.path.equals(this.location))) {
                    String path = td.path.substring(this.location.length());
                    final int i = path.indexOf(47);
                    if (i < 0) {
                        continue;
                    }
                    path = path.substring(0, i);
                    if (path.isEmpty() || list.contains(path)) {
                        continue;
                    }
                    list.add(path);
                }
            }
            this.scrollCategories.setList(list);
        }
        this.scrollCategories.guiLeft = this.guiLeft + 4;
        this.scrollCategories.guiTop = this.guiTop + 14;
        this.addScroll(this.scrollCategories);
        if (this.scrollQuests == null) {
            (this.scrollQuests = new GuiCustomScroll(this, 1)).setSize(130, 200);
        }
        if (this.selectedDomain != null) {
            this.textures.clear();
            final List<TextureData> data2 = this.domains.get(this.selectedDomain);
            final List<String> list2 = new ArrayList<String>();
            String loc = this.location;
            if (this.scrollCategories.hasSelected() && !this.scrollCategories.getSelected().equals(this.up)) {
                loc = loc + this.scrollCategories.getSelected() + '/';
            }
            for (final TextureData td2 : data2) {
                if (td2.path.equals(loc) && !list2.contains(td2.name)) {
                    list2.add(td2.name);
                    this.textures.put(td2.name, td2);
                }
            }
            this.scrollQuests.setList(list2);
        }
        if (this.selectedResource != null) {
            this.scrollQuests.setSelected(this.selectedResource.func_110623_a());
        }
        this.scrollQuests.guiLeft = this.guiLeft + 125;
        this.scrollQuests.guiTop = this.guiTop + 14;
        this.addScroll(this.scrollQuests);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == 2) {
            this.npc.display.setSkinTexture(this.selectedResource.toString());
        }
        this.npc.textureLocation = null;
        this.close();
        this.parent.func_73866_w_();
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        super.func_73863_a(i, j, f);
        this.npc.textureLocation = this.selectedResource;
        this.drawNpc((EntityLivingBase)this.npc, this.guiLeft + 276, this.guiTop + 140, 2.0f, 0);
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        if (scroll == this.scrollQuests) {
            if (scroll.id == 1) {
                final TextureData data = this.textures.get(scroll.getSelected());
                this.selectedResource = new ResourceLocation(this.selectedDomain, data.absoluteName);
            }
        }
        else {
            this.func_73866_w_();
        }
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
        if (scroll == this.scrollCategories) {
            if (this.selectedDomain == null) {
                this.selectedDomain = selection;
            }
            else if (selection.equals(this.up)) {
                final int i = this.location.lastIndexOf(47, this.location.length() - 2);
                if (i < 0) {
                    if (this.location.isEmpty()) {
                        this.selectedDomain = null;
                    }
                    this.location = "";
                }
                else {
                    this.location = this.location.substring(0, i + 1);
                }
            }
            else {
                this.location = this.location + selection + '/';
            }
            this.scrollCategories.selected = -1;
            this.scrollQuests.selected = -1;
            this.func_73866_w_();
        }
        else {
            this.npc.display.setSkinTexture(this.selectedResource.toString());
            this.close();
            this.parent.func_73866_w_();
        }
    }
    
    private void progressFile(final File file) {
        try {
            if (!file.isDirectory() && (file.getName().endsWith(".jar") || file.getName().endsWith(".zip"))) {
                final ZipFile zip = new ZipFile(file);
                final Enumeration<? extends ZipEntry> entries = zip.entries();
                while (entries.hasMoreElements()) {
                    final ZipEntry zipentry = (ZipEntry)entries.nextElement();
                    final String entryName = zipentry.getName();
                    this.addFile(entryName);
                }
                zip.close();
            }
            else if (file.isDirectory()) {
                final int length = file.getAbsolutePath().length();
                this.checkFolder(file, length);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private void checkFolder(final File file, final int length) {
        final File[] files = file.listFiles();
        if (files == null) {
            return;
        }
        for (final File f : files) {
            String name = f.getAbsolutePath().substring(length);
            name = name.replace("\\", "/");
            if (!name.startsWith("/")) {
                name = "/" + name;
            }
            if (f.isDirectory()) {
                this.addFile(name + "/");
                this.checkFolder(f, length);
            }
            else {
                this.addFile(name);
            }
        }
    }
    
    private void addFile(String name) {
        name = name.toLowerCase();
        if (name.startsWith("/")) {
            name = name.substring(1);
        }
        if (!name.startsWith("assets/") || !name.toLowerCase().endsWith(".png")) {
            return;
        }
        name = name.substring(7);
        final int i = name.indexOf(47);
        final String domain = name.substring(0, i);
        name = name.substring(i + 10);
        List<TextureData> list = this.domains.get(domain);
        if (list == null) {
            this.domains.put(domain, list = new ArrayList<TextureData>());
        }
        boolean contains = false;
        for (final TextureData data : list) {
            if (data.absoluteName.equals(name)) {
                contains = true;
                break;
            }
        }
        if (!contains) {
            list.add(new TextureData(domain, name));
        }
    }
    
    class TextureData
    {
        String domain;
        String absoluteName;
        String name;
        String path;
        
        public TextureData(final String domain, final String absoluteName) {
            this.domain = domain;
            final int i = absoluteName.lastIndexOf(47);
            this.name = absoluteName.substring(i + 1);
            this.path = absoluteName.substring(0, i + 1);
            this.absoluteName = "textures/" + absoluteName;
        }
    }
}
