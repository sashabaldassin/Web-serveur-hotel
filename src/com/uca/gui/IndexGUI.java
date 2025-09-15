package com.uca.gui;

import com.uca.entity.ImmeubleEntity;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IndexGUI {

    /**
     * getIndex.
     * @param immeubles la liste de tous les immeubles.
     * @param admin si l'utilisateur est administrateur.
     * @return la page affichant tous les immeubles.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getIndex(List<ImmeubleEntity> immeubles, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();
        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("title", "Accueil");
        input.put("immeubles", immeubles);

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("index/index.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getMention
     * @param admin si l'utilisateur est un administrateur.
     * @return la page affichant les mentions.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de génération du ftl.
     */
    public static String getMention(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("mention.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


}
