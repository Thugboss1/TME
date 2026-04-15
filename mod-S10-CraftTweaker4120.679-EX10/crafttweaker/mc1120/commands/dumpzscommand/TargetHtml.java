// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands.dumpzscommand;

import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import crafttweaker.annotations.ZenDoc;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.ZenTypeNative;
import stanhebben.zenscript.symbols.SymbolType;
import stanhebben.zenscript.symbols.SymbolPackage;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.nio.file.Path;
import java.util.List;
import java.util.Iterator;
import java.net.URL;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.charset.Charset;
import java.nio.file.Paths;
import java.util.Arrays;
import crafttweaker.zenscript.IBracketHandler;
import stanhebben.zenscript.util.Pair;
import crafttweaker.zenscript.GlobalRegistry;
import java.io.IOException;
import crafttweaker.mc1120.CraftTweaker;
import org.apache.commons.io.FileUtils;
import java.io.File;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import stanhebben.zenscript.dump.TreeNode;
import java.util.Comparator;

public class TargetHtml extends DumpZsTarget
{
    private static final String HTML_HEADER = "<!DOCTYPE html>\n<head><link rel=\"stylesheet\" href=\"tree3.css\"> <title>CraftTweaker: ZenScript Language Dump</title></head>";
    private static final String HTML_BODY_START = "<p>CraftTweaker ZenScript language, refer to <a href=\"http://crafttweaker.readthedocs.io/\" target=\"_blank\">this page</a> for more help.</p>";
    private static final String HTML_DIV_START = "<div class=\"css-treeview\"><ul>";
    private static final String HTML_DIV_END = "</ul></div>";
    private static final String HTML_BODY_END = "<p>This File was created using the dumpzs command.</p>";
    private static final Comparator<TreeNode<String>> STRING_TREE_COMPARATOR;
    private int itemCounter;
    
    public TargetHtml() {
        super("html");
        this.itemCounter = 0;
    }
    
    @Override
    public String getDescription() {
        return "Dumps to a local HTML file";
    }
    
    @Override
    public void execute(final ICommandSender sender, final MinecraftServer Server) {
        final TreeNode<String> root = new TreeNode<String>("root");
        final File zsDataFolder = new File("crafttweaker_dump");
        if (!zsDataFolder.exists()) {
            zsDataFolder.mkdirs();
        }
        final URL inputUrlPNG = this.getClass().getResource("/assets/crafttweaker/icons.png");
        try {
            FileUtils.copyURLToFile(inputUrlPNG, new File(zsDataFolder, "icons.png"));
        }
        catch (final IOException e) {
            CraftTweaker.LOG.catching((Throwable)e);
        }
        final URL inputUrlCSS = this.getClass().getResource("/assets/crafttweaker/tree3.css");
        try {
            FileUtils.copyURLToFile(inputUrlCSS, new File(zsDataFolder, "tree3.css"));
        }
        catch (final IOException e2) {
            CraftTweaker.LOG.catching((Throwable)e2);
        }
        final TreeNode<String> bracketNode = root.addChild("Bracket Handlers");
        for (final Pair<Integer, IBracketHandler> pair : GlobalRegistry.getPrioritizedBracketHandlers()) {
            bracketNode.addChild(pair.getValue().getClass().getName() + ", priority: " + pair.getKey());
        }
        final TreeNode<String> types = root.addChild("Types");
        GlobalRegistry.getTypes().getTypeMap().forEach((aClass, zenType) -> {
            final TreeNode<String> zsType = types.addChild(zenType.getName());
            zsType.addChild(aClass.getName());
            return;
        });
        types.children.sort(TargetHtml.STRING_TREE_COMPARATOR);
        final TreeNode<String> globals = root.addChild("Globals");
        GlobalRegistry.getGlobals().forEach((s, iZenSymbol) -> {
            final TreeNode<String> globalName = globals.addChild(s);
            globalName.addChild(iZenSymbol.toString());
            return;
        });
        globals.children.sort(TargetHtml.STRING_TREE_COMPARATOR);
        final TreeNode<String> expansions = root.addChild("Expansions");
        GlobalRegistry.getExpansions().forEach((s, typeExpansion) -> {
            final TreeNode<String> exp = expansions.addChild(s);
            exp.addChild(typeExpansion.getClass().getName());
            return;
        });
        expansions.children.sort(TargetHtml.STRING_TREE_COMPARATOR);
        final TreeNode<String> symbols = root.addChild("Root (Symbol Package)");
        GlobalRegistry.getRoot().getPackages().forEach((s, zenSymbol) -> this.printZenSymbol(s, zenSymbol, symbols));
        this.sortTreeNodes(symbols);
        try {
            final List<String> lines = Arrays.asList("<!DOCTYPE html>\n<head><link rel=\"stylesheet\" href=\"tree3.css\"> <title>CraftTweaker: ZenScript Language Dump</title></head>", "<p>CraftTweaker ZenScript language, refer to <a href=\"http://crafttweaker.readthedocs.io/\" target=\"_blank\">this page</a> for more help.</p>", "<div class=\"css-treeview\"><ul>", this.convertToFlatHTMLStrings(root), "</ul></div>", "<p>This File was created using the dumpzs command.</p>");
            final Path file = Paths.get(zsDataFolder.getAbsolutePath() + "/tree3.html", new String[0]);
            Files.write(file, lines, Charset.forName("UTF-8"), new OpenOption[0]);
        }
        catch (final IOException e3) {
            CraftTweaker.LOG.catching((Throwable)e3);
        }
        sender.func_145747_a(SpecialMessagesChat.getFileOpenText("Dumped content of the GlobalRegistry to a html file §r[§6Click here to open§r]", zsDataFolder.getAbsolutePath() + "/tree3.html"));
    }
    
    private void sortTreeNodes(final TreeNode<String> parentNode) {
        if (parentNode.isLeaf()) {
            return;
        }
        parentNode.children.sort(TargetHtml.STRING_TREE_COMPARATOR);
        for (final TreeNode<String> child : parentNode.children) {
            this.sortTreeNodes(child);
        }
    }
    
    private String convertToFlatHTMLStrings(final TreeNode<String> root) {
        this.itemCounter = 0;
        final StringBuilder sb = new StringBuilder();
        for (final TreeNode<String> child : root.children) {
            sb.append(this.createListBodyString(child));
            sb.append("\n");
        }
        return sb.toString();
    }
    
    private String createListBodyString(final TreeNode<String> node) {
        if (node.isLeaf()) {
            return this.createLeaveString(node);
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("<li><input type=\"checkbox\" id=\"item-").append(this.itemCounter).append("\" /><label for=\"item-").append(this.itemCounter).append("\">").append(node.data).append("</label><ul>");
        ++this.itemCounter;
        for (final TreeNode<String> child : node.children) {
            sb.append(this.createListBodyString(child));
        }
        sb.append("</ul></li>");
        return sb.toString();
    }
    
    private String createLeaveString(final TreeNode<String> node) {
        if (node.isLeaf()) {
            return "<li>" + node.data + "</li>";
        }
        return "";
    }
    
    private void printZenSymbol(final String s, final IZenSymbol zenSymbol, final TreeNode<String> node) {
        if (zenSymbol instanceof SymbolPackage) {
            this.printZenSymbolHelper(zenSymbol, node);
        }
        else {
            final TreeNode<String> n = node.addChild(s);
            n.addChild(zenSymbol.toString());
        }
    }
    
    private void printZenSymbolHelper(final IZenSymbol zenSymbol, final TreeNode<String> node) {
        if (zenSymbol instanceof SymbolPackage) {
            final SymbolPackage symbolPackage = (SymbolPackage)zenSymbol;
            symbolPackage.getPackages().forEach((s1, symbol) -> {
                final TreeNode<String> childNode = this.addToTree(symbol, node);
                this.printZenSymbolHelper(symbol, childNode);
            });
        }
        else if (zenSymbol instanceof SymbolType || zenSymbol instanceof ZenTypeNative) {
            ZenTypeNative typeNative = null;
            if (zenSymbol instanceof SymbolType) {
                final ZenType type = ((SymbolType)zenSymbol).getType();
                if (type instanceof ZenTypeNative) {
                    typeNative = (ZenTypeNative)type;
                }
            }
            else {
                typeNative = (ZenTypeNative)zenSymbol;
            }
            if (typeNative != null) {
                this.addTypeNativeToTree(typeNative, node);
            }
        }
    }
    
    public void addTypeNativeToTree(final ZenTypeNative typeNative, final TreeNode<String> node) {
        typeNative.getMembers().forEach((s, zenNativeMember) -> {
            final TreeNode<String> chNode = node.addChild(s);
            zenNativeMember.getMethods().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final IJavaMethod iJavaMethod = iterator.next();
                final TreeNode<String> n = chNode.addChild("Java Method");
                n.addChild(this.methodToString(iJavaMethod));
            }
            if (zenNativeMember.getGetter() != null) {
                final TreeNode<String> n2 = chNode.addChild("Getter");
                n2.addChild(this.methodToString(zenNativeMember.getGetter()));
            }
            if (zenNativeMember.getSetter() != null) {
                final TreeNode<String> n3 = chNode.addChild("Setter");
                n3.addChild(this.methodToString(zenNativeMember.getSetter()));
            }
            return;
        });
        typeNative.getStaticMembers().forEach((s, zenNativeMember) -> {
            final TreeNode<String> chNode2 = node.addChild("[STATIC] " + s);
            zenNativeMember.getMethods().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final IJavaMethod iJavaMethod2 = iterator2.next();
                final TreeNode<String> n4 = chNode2.addChild("Java Method");
                n4.addChild(this.methodToString(iJavaMethod2));
            }
            if (zenNativeMember.getGetter() != null) {
                final TreeNode<String> n5 = chNode2.addChild("Getter");
                n5.addChild(this.methodToString(zenNativeMember.getGetter()));
            }
            if (zenNativeMember.getSetter() != null) {
                final TreeNode<String> n6 = chNode2.addChild("Setter");
                n6.addChild(this.methodToString(zenNativeMember.getSetter()));
            }
        });
    }
    
    private String methodToString(final IJavaMethod javaMethod) {
        if (javaMethod == null) {
            return "";
        }
        if (javaMethod instanceof JavaMethod) {
            final Method jm = ((JavaMethod)javaMethod).getMethod();
            final StringBuilder sb = new StringBuilder();
            final ZenDoc[] doc = jm.getAnnotationsByType(ZenDoc.class);
            if (doc.length > 0) {
                sb.append(this.encaplseInSpan("########", "green"));
                for (final ZenDoc zenDoc : doc) {
                    sb.append("<br/>");
                    sb.append(this.encaplseInSpan(zenDoc.value(), "green"));
                }
                sb.append(this.encaplseInSpan("<br/>########<br/>", "green"));
            }
            sb.append(Modifier.toString(jm.getModifiers()));
            sb.append(" ");
            sb.append(this.createHoverText(jm.getReturnType().getName(), jm.getReturnType().getSimpleName()));
            sb.append(" ");
            sb.append(this.encaplseInSpan(jm.getName(), "red"));
            sb.append("(");
            final Class<?>[] paras = jm.getParameterTypes();
            final Annotation[][] annos = jm.getParameterAnnotations();
            for (int i = 0; i < paras.length; ++i) {
                for (int j = 0; j < annos[i].length; ++j) {
                    sb.append(this.encaplseInSpan("@" + annos[i][j].annotationType().getSimpleName() + " ", "gold"));
                }
                sb.append(this.createHoverText(paras[i].getName(), paras[i].getSimpleName()));
                if (i != paras.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append(")");
            return sb.toString();
        }
        return javaMethod.toString();
    }
    
    private String colorClassName(final String name) {
        final int lastDot = name.lastIndexOf(".");
        if (lastDot > 0) {
            return name.substring(0, lastDot + 1) + this.encaplseInSpan(name.substring(lastDot + 1, name.length()), "DarkOrange");
        }
        return this.encaplseInSpan(name, "DarkOrange");
    }
    
    private String encaplseInSpan(final String value, final String color) {
        return "<span style=\"color:" + color + "\">" + value + "</span>";
    }
    
    private String createHoverText(final String hoverText, final String mainText) {
        return "<span title=\"" + hoverText + "\">" + mainText + "</span>";
    }
    
    private TreeNode<String> addToTree(final IZenSymbol symbol, TreeNode<String> node) {
        String name;
        if (symbol instanceof SymbolPackage) {
            name = null;
        }
        else if (symbol instanceof SymbolType) {
            name = ((SymbolType)symbol).getType().getName();
        }
        else {
            name = symbol.toString();
        }
        if (name != null) {
            final String[] split2;
            final String[] split = split2 = name.split("\\.");
            for (final String s : split2) {
                TreeNode<String> childNode = node.findTreeNode(s);
                if (childNode == null) {
                    childNode = node.addChild(s);
                }
                node = childNode;
            }
        }
        return node;
    }
    
    static {
        STRING_TREE_COMPARATOR = ((o1, o2) -> ((String)o1.data).compareToIgnoreCase((String)o2.data));
    }
}
