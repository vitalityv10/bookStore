package com.vintoniak.controller;

import com.vintoniak.utils.FirebaseConfig;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public abstract class BaseServlet extends HttpServlet {
    private Configuration freemarkerConfig;

    @Override
    public void init() throws ServletException {
        Object config = getServletContext().getAttribute("freemarkerConfig");

        if (config instanceof Configuration) {
            this.freemarkerConfig = (Configuration) config;
            return;
        }

        Configuration configuration = new Configuration(Configuration.VERSION_2_3_34);
        configuration.setServletContextForTemplateLoading(
                getServletContext(),
                "/WEB-INF/templates"
        );
        configuration.setDefaultEncoding("UTF-8");

        this.freemarkerConfig = configuration;
    }

    protected void renderTemplate(HttpServletRequest req,
                                HttpServletResponse resp,
                                String templateName,
                                Map<String, Object> model)
            throws IOException, ServletException {

        resp.setContentType("text/html; charset=UTF-8");

        try {
            Map<String, Object> mergedModel = new HashMap<>();

            mergedModel.putAll(FirebaseConfig.getFirebaseWebConfig());

            mergedModel.put("contextPath", req.getContextPath());

            Enumeration<String> attributeNames = req.getAttributeNames();
            while (attributeNames.hasMoreElements()) {
                String name = attributeNames.nextElement();
                mergedModel.put(name, req.getAttribute(name));
            }

            mergedModel.putAll(model);

            Template template = freemarkerConfig.getTemplate(templateName);
            template.process(mergedModel, resp.getWriter());

        } catch (TemplateException e) {
            throw new ServletException("Failed to render template: " + templateName, e);
        }
    }

}