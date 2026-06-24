package com.first.OnlineVideoStreaming.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.first.OnlineVideoStreaming.Entity.HistoryEntity;
import com.first.OnlineVideoStreaming.Entity.UserEntity;
import com.first.OnlineVideoStreaming.Entity.VideoEntity;
import com.first.OnlineVideoStreaming.repository.HistoryRepository;
import com.first.OnlineVideoStreaming.repository.UserRepository;
import com.first.OnlineVideoStreaming.repository.VideoRepository;

import java.util.List;
@Service
public class HistoryService {
        @Autowired
        private HistoryRepository historyRepository;
        @Autowired
        private VideoRepository videoRepository;  

        public List<HistoryEntity> getHistoryByUserId(int userId) {
            return historyRepository.findByUser_UserId(userId);
        }

        public String addHistory(HistoryEntity history) {
            historyRepository.save(history);
            return "History record added successfully!";
        }

        public String deleteHistory(int id) {
            if (historyRepository.existsById(id)) {
                historyRepository.deleteById(id);
                return "History record deleted successfully!";
            }
            return "History record not found!";
        }

        public String updateHistoryVideoId(int historyId, int newVideo) {
            if (historyRepository.existsById(historyId)) {
                VideoEntity newVideoEntity = videoRepository.findById(newVideo).orElse(null);
                if (newVideoEntity == null) {
                    return "New video not found!";
                }
                HistoryEntity history = historyRepository.findById(historyId).get();
                history.setVideo(newVideoEntity);
                historyRepository.save(history);
                return "History record updated successfully!";
            }
            return "History record not found!";
        }

        @Autowired
        private UserRepository userRepository;
        public HistoryEntity addHistoryToUser(HistoryEntity hrdata) {
            UserEntity user = userRepository.findById(hrdata.getUser().getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            VideoEntity video = videoRepository.findById(hrdata.getVideo().getId())
                    .orElseThrow(() -> new RuntimeException("Video not found"));

            hrdata.setUser(user);
            hrdata.setVideo(video);

            return historyRepository.save(hrdata);
        }
}
