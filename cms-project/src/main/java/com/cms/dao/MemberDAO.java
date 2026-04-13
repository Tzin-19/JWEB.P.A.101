package com.cms.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.mindrot.jbcrypt.BCrypt;

import com.cms.model.Member;
import com.cms.util.HibernateUtil;

public class MemberDAO {

    /** Lưu member mới, password được hash bằng BCrypt */
    public boolean save(Member member) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            // Hash password trước khi lưu
            member.setPassword(BCrypt.hashpw(member.getPassword(), BCrypt.gensalt()));
            session.save(member);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /** Xác thực login: so sánh password plain với hash trong DB */
    public Member authenticate(String username, String plainPassword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Member> query = session.createQuery(
                "FROM Member WHERE username = :username", Member.class);
            query.setParameter("username", username);
            Member member = query.uniqueResult();
            if (member != null && BCrypt.checkpw(plainPassword, member.getPassword())) {
                return member;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Kiểm tra username đã tồn tại chưa */
    public boolean existsByUsername(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(m) FROM Member m WHERE m.username = :username", Long.class);
            query.setParameter("username", username);
            return query.uniqueResult() > 0;
        }
    }

    /** Cập nhật thông tin profile (không đổi password) */
    public boolean update(Member member) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(member);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public Member findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Member.class, id);
        }
    }
}
