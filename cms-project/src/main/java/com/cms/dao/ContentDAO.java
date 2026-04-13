package com.cms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.cms.model.Content;
import com.cms.util.HibernateUtil;

public class ContentDAO {

    public boolean save(Content content) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(content);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Content content) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(content);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Content c = session.get(Content.class, id);
            if (c != null) session.delete(c);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public Content findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Content.class, id);
        }
    }

    /** Lấy tất cả bài viết, sắp xếp theo sort rồi createDate */
    public List<Content> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Content ORDER BY sort ASC, createDate DESC", Content.class).list();
        }
    }

    /** Tìm kiếm theo title hoặc brief */
    public List<Content> search(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Content> query = session.createQuery(
                "FROM Content WHERE title LIKE :kw OR brief LIKE :kw ORDER BY sort ASC, createDate DESC",
                Content.class);
            query.setParameter("kw", "%" + keyword + "%");
            return query.list();
        }
    }

    /** Lấy bài viết của một tác giả */
    public List<Content> findByAuthor(int authorId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Content> query = session.createQuery(
                "FROM Content WHERE authorId = :aid ORDER BY createDate DESC", Content.class);
            query.setParameter("aid", authorId);
            return query.list();
        }
    }
}
