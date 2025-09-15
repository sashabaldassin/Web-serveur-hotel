package com.uca.gui;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class ConnectionGUI {

    /**
     * getConnection.
     * @return la page d'authentification.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getConnections(String ref) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();
        input.put("admin", false);
        input.put("ref", ref);

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("connection/connection.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }
}
